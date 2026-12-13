
import java.util.Arrays;
import java.util.Comparator;

public class BinaryHeap<T> {

    protected T[] a;
    protected int n;
    protected Comparator<T> c;

    @SuppressWarnings("unchecked")
    public BinaryHeap(Comparator<T> c) {
        this.c = c;
        a = (T[]) new Object[1];
        n = 0;
    }

    protected void resize() {
        a = Arrays.copyOf(a, Math.max(2 * n, 1));
    }

    protected int left(int i) {
        return 2 * i + 1;
    }

    protected int right(int i) {
        return 2 * i + 2;
    }

    protected int parent(int i) {
        return (i - 1) / 2;
    }

    public int size() {
        return n;
    }

    protected void swap(int i, int j) {
        T x = a[i];
        a[i] = a[j];
        a[j] = x;
    }

    public boolean add(T x) {
        if (n + 1 > a.length) {
            resize();
        }

        a[n++] = x;
        bubbleUp(n - 1);

        return true;
    }

    protected void bubbleUp(int i) {
        int p = parent(i);

        while (i > 0 && c.compare(a[i], a[p]) < 0) {
            swap(i, p);
            i = p;
            p = parent(i);
        }
    }

    protected void trickleDown(int i) {
        do {
            int j = -1;
            int r = right(i);

            if (r < n && c.compare(a[r], a[i]) < 0) {
                int l = left(i);

                if (c.compare(a[l], a[r]) < 0) {
                    j = l;
                } else {
                    j = r;
                }
            } else {
                int l = left(i);

                if (l < n && c.compare(a[l], a[i]) < 0) {
                    j = l;
                }
            }

            if (j >= 0) {
                swap(i, j);
            }

            i = j;

        } while (i >= 0);
    }

    public T peek() {
        return n == 0 ? null : a[0];
    }

    public T remove() {
        return n == 0 ? null : remove(0);
    }

    // Exercise 10.3: Remove an element at any index
    public T remove(int i) {
        if (i < 0 || i >= n) {
            throw new IndexOutOfBoundsException(
                "Invalid heap index: " + i
            );
        }

        // Save the element being removed
        T x = a[i];

        // Replace it with the last element
        a[i] = a[n - 1];

        // Decrease the heap size
        n--;
        a[n] = null;

        // Restore the heap property
        if (i < n) {
            if (i > 0 &&
                c.compare(a[i], a[parent(i)]) < 0) {

                bubbleUp(i);

            } else {
                trickleDown(i);
            }
        }

        return x;
    }

    public T get(int i) {
        if (i < 0 || i >= n) {
            throw new IndexOutOfBoundsException();
        }

        return a[i];
    }

    // Check whether the min-heap property is satisfied
    public boolean isValidHeap() {
        for (int i = 1; i < n; i++) {
            if (c.compare(a[parent(i)], a[i]) > 0) {
                return false;
            }
        }

        return true;
    }

    public void printHeap() {
        System.out.println(
            Arrays.toString(Arrays.copyOf(a, n))
        );
    }
}
