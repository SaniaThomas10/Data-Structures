import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ChainedHashTable<T> {

    private List<T>[] t;
    private int n;
    private int d;
    private int z;

    public ChainedHashTable() {
        d = 1;
        n = 0;
        z = new Random().nextInt() | 1;
        t = allocTable(1 << d);
    }

    @SuppressWarnings("unchecked")
    private List<T>[] allocTable(int size) {
        List<T>[] table = new ArrayList[size];

        for (int i = 0; i < size; i++) {
            table[i] = new ArrayList<T>();
        }

        return table;
    }

    private int hash(T x) {
        return (z * x.hashCode()) >>> (32 - d);
    }

    public T find(T x) {
        for (T y : t[hash(x)]) {
            if (y.equals(x))
                return y;
        }

        return null;
    }

    public boolean add(T x) {
        if (find(x) != null)
            return false;

        if (n + 1 > t.length)
            resize();

        t[hash(x)].add(x);
        n++;

        return true;
    }

    private void resize() {
        List<T>[] oldTable = t;

        d++;
        t = allocTable(1 << d);
        n = 0;

        for (List<T> bucket : oldTable) {
            for (T x : bucket) {
                add(x);
            }
        }
    }

    public int size() {
        return n;
    }
}