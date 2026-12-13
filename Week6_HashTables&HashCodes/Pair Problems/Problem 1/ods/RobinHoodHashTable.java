package ods;

public class RobinHoodHashTable<T>
        extends LinearHashTable<T> {

    public RobinHoodHashTable(T nil) {
        super(nil);
    }

    // Calculate how far an item is from its hash value
    private int displacement(T x, int i) {
        return (i - hash(x) + t.length) % t.length;
    }

    @Override
    public boolean add(T x) {

        // Prevent duplicate entries
        if (find(x) != null)
            return false;

        // Maintain maximum 50% occupancy
        if (2 * (q + 1) > t.length)
            resize();

        insert(x);

        return true;
    }

    private void insert(T x) {

        int i = hash(x);

        while (t[i] != null && t[i] != del) {

            int incoming = displacement(x, i);
            int existing = displacement(t[i], i);

            // Give the cell to the item with
            // the larger displacement
            if (incoming > existing) {

                T temp = t[i];
                t[i] = x;
                x = temp;
            }

            // Move to the next cell
            i = (i + 1) % t.length;
        }

        if (t[i] == null)
            q++;

        t[i] = x;
        n++;
    }

    @Override
    protected void resize() {

        d = 1;

        while ((1 << d) < 3 * n)
            d++;

        T[] oldTable = t;

        t = f.newArray(1 << d);

        n = 0;
        q = 0;

        // Reinsert using Robin Hood hashing
        for (T x : oldTable) {

            if (x != null && x != del)
                insert(x);
        }
    }
}