
import ods.BinaryTree;

public class Main {

    public static class Node extends BinaryTree.BTNode<Node> {

        int value;

        public Node() {
            this(0);
        }

        public Node(int value) {
            this.value = value;
        }
    }

    static class TestTree extends BinaryTree<Node> {

        int testsPassed = 0;

        TestTree() {
            super(new Node(0), null);
        }

        void setRoot(Node root) {

            r = root;

            if (r != null)
                r.parent = null;
        }

        // Creates a size-balanced binary tree
        Node buildBalanced(int n) {

            if (n == 0)
                return null;

            Node u = new Node(n);

            int leftSize = (n - 1) / 2;
            int rightSize = n - 1 - leftSize;

            u.left = buildBalanced(leftSize);
            u.right = buildBalanced(rightSize);

            if (u.left != null)
                u.left.parent = u;

            if (u.right != null)
                u.right.parent = u;

            return u;
        }

        // Creates a left-skewed binary tree
        Node buildLeftSkewed(int n) {

            if (n == 0)
                return null;

            Node root = new Node(0);
            Node current = root;

            for (int i = 1; i < n; i++) {

                current.left = new Node(i);
                current.left.parent = current;
                current = current.left;
            }

            return root;
        }

        // Creates a right-skewed binary tree
        Node buildRightSkewed(int n) {

            if (n == 0)
                return null;

            Node root = new Node(0);
            Node current = root;

            for (int i = 1; i < n; i++) {

                current.right = new Node(i);
                current.right.parent = current;
                current = current.right;
            }

            return root;
        }

        // Creates the tree shown in Figure 6.10
        Node buildFigure610() {

            Node[] nodes = new Node[12];

            for (int i = 0; i < 12; i++) {
                nodes[i] = new Node(i);
            }

            nodes[0].left = nodes[1];
            nodes[0].right = nodes[6];

            nodes[1].left = nodes[2];
            nodes[1].right = nodes[3];

            nodes[3].left = nodes[4];
            nodes[3].right = nodes[5];

            nodes[6].left = nodes[7];
            nodes[6].right = nodes[9];

            nodes[7].left = nodes[8];

            nodes[9].left = nodes[10];
            nodes[9].right = nodes[11];

            // Assign parent pointers
            for (Node u : nodes) {

                if (u.left != null)
                    u.left.parent = u;

                if (u.right != null)
                    u.right.parent = u;
            }

            return nodes[0];
        }

        // Tests correctness and execution time
        void test(String label, Node root, boolean expected) {

            setRoot(root);

            long start = System.nanoTime();

            boolean result = isBalanced();

            long end = System.nanoTime();

            double time = (end - start) / 1000000.0;

            System.out.println(label);
            System.out.println("Expected: " + expected);
            System.out.println("Result: " + result);

            System.out.printf("Time: %.6f ms%n", time);

            if (result != expected)
                throw new AssertionError(label);

            testsPassed++;

            System.out.println("Status: Passed");
            System.out.println();
        }
    }

    public static void main(String[] args) {

        TestTree tree = new TestTree();

        System.out.println(
            "Exercise 6.6 - Size-Balanced Binary Tree"
        );

        System.out.println(
            "========================================"
        );

        System.out.println();

        // Test 1: Empty tree
        tree.test(
            "Empty tree",
            null,
            true
        );

        // Test 2: Single node
        tree.test(
            "Single node",
            new Node(1),
            true
        );

        // Test 3: Balanced tree
        tree.test(
            "Balanced tree - 7 nodes",
            tree.buildBalanced(7),
            true
        );

        // Test 4: Balanced tree
        tree.test(
            "Balanced tree - 10 nodes",
            tree.buildBalanced(10),
            true
        );

        // Test 5: Left-skewed tree
        tree.test(
            "Left-skewed tree - 10 nodes",
            tree.buildLeftSkewed(10),
            false
        );

        // Test 6: Right-skewed tree
        tree.test(
            "Right-skewed tree - 10 nodes",
            tree.buildRightSkewed(10),
            false
        );

        // Test 7: Balanced root with unbalanced subtree
        Node root = new Node(0);

        root.left = tree.buildLeftSkewed(3);
        root.right = tree.buildBalanced(3);

        root.left.parent = root;
        root.right.parent = root;

        tree.test(
            "Balanced root with unbalanced subtree",
            root,
            false
        );

        // Tests 8-12: Large balanced trees
        int[] sizes = {
            10000,
            20000,
            40000,
            80000,
            160000
        };

        for (int n : sizes) {

            tree.test(
                "Large balanced tree - " + n + " nodes",
                tree.buildBalanced(n),
                true
            );
        }

        // Test 13: Large left-skewed tree
        tree.test(
            "Left-skewed tree - 1000 nodes",
            tree.buildLeftSkewed(1000),
            false
        );

        // Test 14: Large right-skewed tree
        tree.test(
            "Right-skewed tree - 1000 nodes",
            tree.buildRightSkewed(1000),
            false
        );

        // Test 15: Large tree with an unbalanced root
        Node largeRoot = new Node(0);

        largeRoot.left = tree.buildBalanced(80000);
        largeRoot.right = tree.buildBalanced(40000);

        largeRoot.left.parent = largeRoot;
        largeRoot.right.parent = largeRoot;

        tree.test(
            "Unbalanced tree - 120001 nodes",
            largeRoot,
            false
        );

        // Test 16: Figure 6.10 from the textbook
        tree.test(
            "Figure 6.10 - 12 nodes",
            tree.buildFigure610(),
            false
        );

        System.out.println(
            "All " + tree.testsPassed + " tests passed."
        );
    }
}
