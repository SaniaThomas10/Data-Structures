import java.util.HashMap;
import java.util.ArrayList;

public class ModifiedXFastTrie {

    private static final int W = 32;
    private static final long LIMIT = 1L << W;

    private static class Node {

        long minimum;
        long maximum;

        Node(long x) {
            minimum = x;
            maximum = x;
        }
    }

    private final ArrayList<HashMap<Long, Node>> t =
            new ArrayList<>();

    private int n = 0;

    public ModifiedXFastTrie() {

        for (int i = 0; i <= W; i++) {
            t.add(new HashMap<>());
        }
    }

    public int size() {
        return n;
    }

    private void validate(long x) {

        if (x < 0 || x >= LIMIT) {
            throw new IllegalArgumentException(
                    "Value must be an unsigned 32-bit integer");
        }
    }

    private long prefix(long x, int depth) {
        return x >>> (W - depth);
    }

    public boolean add(long x) {

        validate(x);

        if (t.get(W).containsKey(x)) {
            return false;
        }

        for (int depth = 0; depth <= W; depth++) {

            long p = prefix(x, depth);

            Node node = t.get(depth).get(p);

            if (node == null) {

                t.get(depth).put(p, new Node(x));

            } else {

                node.minimum = Math.min(node.minimum, x);
                node.maximum = Math.max(node.maximum, x);
            }
        }

        n++;

        return true;
    }

    public boolean remove(long x) {

        validate(x);

        if (t.get(W).remove(x) == null) {
            return false;
        }

        for (int depth = W - 1; depth >= 0; depth--) {

            long p = prefix(x, depth);

            Node left = t.get(depth + 1).get(p * 2);

            Node right = t.get(depth + 1).get(p * 2 + 1);

            if (left == null && right == null) {

                t.get(depth).remove(p);

            } else {

                Node node = t.get(depth).get(p);

                node.minimum = left != null
                        ? left.minimum : right.minimum;

                node.maximum = right != null
                        ? right.maximum : left.maximum;
            }
        }

        n--;

        return true;
    }

    // Determines whether the current block or the
    // immediately following block contains a successor.

    private boolean hasSuccessor(long x, int k) {

        int depth = W - k;

        long p = x >>> k;

        Node current = t.get(depth).get(p);

        if (current != null && current.maximum >= x) {
            return true;
        }

        Node next = t.get(depth).get(p + 1);

        return next != null;
    }

    // Returns the successor from the smallest
    // successful block level.

    private Long getSuccessor(long x, int k) {

        int depth = W - k;

        long p = x >>> k;

        Node current = t.get(depth).get(p);

        if (current != null && current.maximum >= x) {

            return current.maximum;
        }

        Node next = t.get(depth).get(p + 1);

        if (next != null) {
            return next.minimum;
        }

        return null;
    }

    // Original-style O(log w) prefix search.

    public Long find(long x) {

        validate(x);

        if (n == 0) {
            return null;
        }

        if (!hasSuccessor(x, W)) {
            return null;
        }

        int low = -1;
        int high = W;

        while (high - low > 1) {

            int mid = (low + high) / 2;

            if (hasSuccessor(x, mid)) {
                high = mid;
            } else {
                low = mid;
            }
        }

        return getSuccessor(x, high);
    }

    // Part 1:
    // Expected O(1 + log d(x))

    public Long findLog(long x) {

        validate(x);

        if (t.get(W).containsKey(x)) {
            return x;
        }

        for (int k = 0; k <= W; k++) {

            if (hasSuccessor(x, k)) {

                return getSuccessor(x, k);
            }
        }

        return null;
    }

    // Part 2:
    // Expected O(1 + log log d(x))

    public Long findLogLog(long x) {

        validate(x);

        if (t.get(W).containsKey(x)) {
            return x;
        }

        if (hasSuccessor(x, 0)) {
            return getSuccessor(x, 0);
        }

        int low = 0;
        int high = 1;

        // Exponential search

        while (!hasSuccessor(x, high)) {

            if (high == W) {
                return null;
            }

            low = high;

            high = Math.min(W, high * 2);
        }

        // Binary search

        while (high - low > 1) {

            int mid = (low + high) / 2;

            if (hasSuccessor(x, mid)) {

                high = mid;

            } else {

                low = mid;
            }
        }

        return getSuccessor(x, high);
    }
}