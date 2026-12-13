package ods;

import java.util.Iterator;
import java.util.Random;
import java.util.NoSuchElementException;

public class LinearHashTable<T> implements USet<T> {

    protected static final int w = 32;
    protected static final int r = 8;

    Factory<T> f;

    T[] t;
    T del;

    int n;
    int d;
    int q;

    // Tabulation hashing array
    protected static final int[][] tab = new int[4][256];

    static {
        Random random = new Random(42);

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 256; j++) {
                tab[i][j] = random.nextInt();
            }
        }
    }

    // Constructor
    @SuppressWarnings("unchecked")
    public LinearHashTable(T nil) {

        this.del = nil;

        f = new Factory<T>(
                (Class<T>) nil.getClass());

        d = 1;
        n = 0;
        q = 0;

        t = f.newArray(1 << d);
    }

    // Calculate hash value
    protected int hash(T x) {

        int h = x.hashCode();

        return (tab[0][h & 0xff]
                ^ tab[1][(h >>> 8) & 0xff]
                ^ tab[2][(h >>> 16) & 0xff]
                ^ tab[3][(h >>> 24) & 0xff])
                >>> (w - d);
    }

    // Resize the hash table
    protected void resize() {

        d = 1;

        while ((1 << d) < 3 * n)
            d++;

        T[] oldTable = t;

        t = f.newArray(1 << d);

        q = n;

        for (int k = 0; k < oldTable.length; k++) {

            if (oldTable[k] != null &&
                oldTable[k] != del) {

                int i = hash(oldTable[k]);

                while (t[i] != null) {
                    i = (i == t.length - 1)
                            ? 0 : i + 1;
                }

                t[i] = oldTable[k];
            }
        }
    }

    // Add an element using regular linear probing
    @Override
    public boolean add(T x) {

        if (find(x) != null)
            return false;

        if (2 * (q + 1) > t.length)
            resize();

        int i = hash(x);

        while (t[i] != null && t[i] != del) {

            i = (i == t.length - 1)
                    ? 0 : i + 1;
        }

        if (t[i] == null)
            q++;

        n++;
        t[i] = x;

        return true;
    }

    // Alternative insertion method
    public boolean add2(T x) {

        return add(x);
    }

    // Find an element
    @Override
    public T find(T x) {

        int i = hash(x);

        while (t[i] != null) {

            if (t[i] != del && x.equals(t[i]))
                return t[i];

            i = (i == t.length - 1)
                    ? 0 : i + 1;
        }

        return null;
    }

    // Remove an element
    @Override
    public T remove(T x) {

        int i = hash(x);

        while (t[i] != null) {

            T y = t[i];

            if (y != del && x.equals(y)) {

                t[i] = del;
                n--;

                if (8 * n < t.length)
                    resize();

                return y;
            }

            i = (i == t.length - 1)
                    ? 0 : i + 1;
        }

        return null;
    }

    // Return number of elements
    @Override
    public int size() {
        return n;
    }

    // Clear the hash table
    @Override
    public void clear() {

        n = 0;
        q = 0;
        d = 1;

        t = f.newArray(1 << d);
    }

    // Iterator
    @Override
    public Iterator<T> iterator() {

        return new Iterator<T>() {

            int i = 0;

            @Override
            public boolean hasNext() {

                while (i < t.length &&
                      (t[i] == null || t[i] == del)) {

                    i++;
                }

                return i < t.length;
            }

            @Override
            public T next() {

                if (!hasNext())
                    throw new NoSuchElementException();

                return t[i++];
            }
        };
    }
}