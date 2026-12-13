
package ods;

public class MergeRedBlackTree extends RedBlackTree<Integer> {

    public MergeRedBlackTree() {
        super();
    }

    // Create a second tree with the same nil node
    public MergeRedBlackTree(MergeRedBlackTree other) {

        super();

        nil = other.nil;
        r = nil;
    }

    // Calculate the black height
    public int blackHeight() {

        int h = 0;

        Node<Integer> u = r;

        while (u != nil) {

            h += u.colour;
            u = u.left;
        }

        return h;
    }

    // Merge two red-black trees
    public void merge(MergeRedBlackTree other) {

        // Make sure the trees are compatible
        if (other == this || nil != other.nil) {

            throw new IllegalArgumentException(
                    "Distinct trees must share nil");
        }

        if (blackHeight() != other.blackHeight()) {

            throw new IllegalArgumentException(
                    "Different black heights");
        }

        // Both trees are empty
        if (n == 0) {
            return;
        }

        // Find the largest key in T1
        Node<Integer> max = r;

        while (max.right != nil) {
            max = max.right;
        }

        // Find the smallest key in T2
        Node<Integer> min = other.r;

        while (min.left != nil) {
            min = min.left;
        }

        // Check the order of the keys
        if (max.x >= min.x) {

            throw new IllegalArgumentException(
                    "Invalid key order");
        }

        // Remove the largest key from T1
        int key = max.x;

        remove(key);

        int h = blackHeight();
        int k = other.blackHeight();

        // Create a connecting node
        Node<Integer> bridge = newNode(key);

        bridge.left = r;

        if (r != nil) {
            r.parent = bridge;
        }

        // Case 1: Both black heights are still equal
        if (h == k) {

            bridge.colour = black;

            bridge.right = other.r;
            other.r.parent = bridge;

            r = bridge;

        } else {

            // Case 2: T1 has a smaller black height
            Node<Integer> u = other.r;
            Node<Integer> p = nil;

            // Find a subtree with matching black height
            while (k > h || u.colour == red) {

                p = u;
                k -= u.colour;
                u = u.left;
            }

            bridge.colour = red;
            bridge.right = u;
            bridge.parent = p;

            if (u != nil) {
                u.parent = bridge;
            }

            p.left = bridge;
            r = other.r;

            // Restore the red-black tree properties
            addFixup(bridge);
        }

        // Update the size of the merged tree
        n += other.n + 1;

        // Empty the second tree
        other.r = nil;
        other.n = 0;
    }

    // Check that the resulting tree is valid
    public void check() {

        verify();

        if (r.colour != black ||
                (r != nil && r.parent != nil)) {

            throw new AssertionError("Invalid root");
        }
    }
}
