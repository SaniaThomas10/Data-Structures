
public class SimplifiedBinaryTrie {

    private static final int W = 32;

    private static class Node {

        Node[] child = new Node[2];

        Node parent;

        Integer x;
    }

    private Node root = new Node();

    private int n = 0;

    public int size() {
        return n;
    }

    // Transform signed integers into unsigned bit order
    private int bit(int x, int i) {

        return ((x ^ Integer.MIN_VALUE)
                >>> (W - i - 1)) & 1;
    }

    // Add a value to the trie
    public boolean add(int x) {

        Node u = root;

        for (int i = 0; i < W; i++) {

            int c = bit(x, i);

            if (u.child[c] == null) {

                u.child[c] = new Node();

                u.child[c].parent = u;
            }

            u = u.child[c];
        }

        // Do not insert duplicate values
        if (u.x != null) {
            return false;
        }

        u.x = x;

        n++;

        return true;
    }

    // Find the smallest value greater than or equal to x
    public Integer find(int x) {

        if (n == 0) {
            return null;
        }

        Node u = root;

        for (int i = 0; i < W; i++) {

            int c = bit(x, i);

            if (u.child[c] == null) {

                // Missing left child:
                // Search the right subtree
                if (c == 0 && u.child[1] != null) {

                    return minimum(u.child[1]);
                }

                // Otherwise, backtrack through parents
                while (u.parent != null) {

                    Node p = u.parent;

                    // Find an available right subtree
                    if (p.child[0] == u
                            && p.child[1] != null) {

                        return minimum(p.child[1]);
                    }

                    u = p;
                }

                // No successor exists
                return null;
            }

            u = u.child[c];
        }

        // Exact match
        return u.x;
    }

    // Find the smallest value in a subtree
    private Integer minimum(Node u) {

        while (u.x == null) {

            if (u.child[0] != null) {

                u = u.child[0];

            } else {

                u = u.child[1];
            }
        }

        return u.x;
    }

    // Remove a value from the trie
    public boolean remove(int x) {

        Node u = root;

        // Locate the value
        for (int i = 0; i < W; i++) {

            int c = bit(x, i);

            if (u.child[c] == null) {
                return false;
            }

            u = u.child[c];
        }

        if (u.x == null) {
            return false;
        }

        u.x = null;

        // Remove unnecessary nodes
        while (u != root
                && u.child[0] == null
                && u.child[1] == null) {

            Node p = u.parent;

            if (p.child[0] == u) {

                p.child[0] = null;

            } else {

                p.child[1] = null;
            }

            u = p;
        }

        n--;

        return true;
    }
}
