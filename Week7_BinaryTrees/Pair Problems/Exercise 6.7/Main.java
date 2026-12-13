
import ods.NumberedBinaryTree;
import ods.NumberedBinaryTree.Node;

public class Main {

    // Constructs Figure 6.10 from the textbook
    public static Node[] buildFigure610() {

        Node[] nodes = new Node[12];

        for (int i = 0; i < nodes.length; i++) {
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

        return nodes;
    }

    // Creates a large balanced binary tree
    public static Node buildBalanced(int n) {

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

    // Assigns all three traversal numbers
    public static void numberTree(NumberedBinaryTree tree) {

        tree.preOrderNumber();
        tree.inOrderNumber();
        tree.postOrderNumbers();
    }

    // Prints and verifies Figure 6.10
    public static void testFigure610() {

        NumberedBinaryTree tree =
                new NumberedBinaryTree();

        Node[] nodes = buildFigure610();

        tree.setRoot(nodes[0]);

        numberTree(tree);

        int[] expectedInOrder = {
            5, 1, 0, 3, 2, 4,
            8, 7, 6, 10, 9, 11
        };

        int[] expectedPostOrder = {
            11, 4, 0, 3, 1, 2,
            10, 6, 5, 9, 7, 8
        };

        System.out.println("Figure 6.10 - Traversal Numbering");
        System.out.println("================================");

        System.out.printf(
            "%-8s %-12s %-12s %-12s%n",
            "Node", "Pre-Order", "In-Order", "Post-Order"
        );

        for (int i = 0; i < nodes.length; i++) {

            Node u = nodes[i];

            System.out.printf(
                "%-8d %-12d %-12d %-12d%n",
                u.value,
                u.preOrder,
                u.inOrder,
                u.postOrder
            );

            if (u.preOrder != i ||
                u.inOrder != expectedInOrder[i] ||
                u.postOrder != expectedPostOrder[i]) {

                throw new AssertionError(
                    "Incorrect numbering for node " + i
                );
            }
        }

        System.out.println();
        System.out.println("Figure 6.10 test: Passed");
        System.out.println();
    }

    // Tests an empty tree
    public static void testEmptyTree() {

        NumberedBinaryTree tree =
                new NumberedBinaryTree();

        numberTree(tree);

        if (tree.size() != 0)
            throw new AssertionError("Empty tree failed");

        System.out.println("Empty tree test: Passed");
    }

    // Tests a tree with one node
    public static void testSingleNode() {

        NumberedBinaryTree tree =
                new NumberedBinaryTree();

        Node root = new Node(1);

        tree.setRoot(root);

        numberTree(tree);

        if (root.preOrder != 0 ||
            root.inOrder != 0 ||
            root.postOrder != 0) {

            throw new AssertionError(
                "Single node test failed"
            );
        }

        System.out.println("Single node test: Passed");
    }

    // Verifies that each numbering contains
    // every integer from 0 to n - 1 exactly once
    public static void verifyNumbers(
            Node u,
            boolean[] pre,
            boolean[] in,
            boolean[] post) {

        if (u == null)
            return;

        checkNumber(u.preOrder, pre);
        checkNumber(u.inOrder, in);
        checkNumber(u.postOrder, post);

        verifyNumbers(u.left, pre, in, post);
        verifyNumbers(u.right, pre, in, post);
    }

    private static void checkNumber(
            int number, boolean[] seen) {

        if (number < 0 ||
            number >= seen.length ||
            seen[number]) {

            throw new AssertionError(
                "Invalid traversal number: " + number
            );
        }

        seen[number] = true;
    }

    // Measures execution time for large trees
    public static void testLargeTree(int n) {

        NumberedBinaryTree tree =
                new NumberedBinaryTree();

        tree.setRoot(buildBalanced(n));

        long start = System.nanoTime();

        tree.preOrderNumber();

        long preEnd = System.nanoTime();

        tree.inOrderNumber();

        long inEnd = System.nanoTime();

        tree.postOrderNumbers();

        long postEnd = System.nanoTime();

        double preTime =
                (preEnd - start) / 1000000.0;

        double inTime =
                (inEnd - preEnd) / 1000000.0;

        double postTime =
                (postEnd - inEnd) / 1000000.0;

        double totalTime =
                (postEnd - start) / 1000000.0;

        // Verify numbering outside the timed section
        boolean[] pre = new boolean[n];
        boolean[] in = new boolean[n];
        boolean[] post = new boolean[n];

        verifyNumbers(tree.getRoot(), pre, in, post);

        for (int i = 0; i < n; i++) {

            if (!pre[i] || !in[i] || !post[i]) {

                throw new AssertionError(
                    "Missing traversal number: " + i
                );
            }
        }

        System.out.printf("N = %,d%n", n);

        System.out.printf(
            "Pre-Order Time: %.6f ms%n", preTime
        );

        System.out.printf(
            "In-Order Time: %.6f ms%n", inTime
        );

        System.out.printf(
            "Post-Order Time: %.6f ms%n", postTime
        );

        System.out.printf(
            "Total Time: %.6f ms%n", totalTime
        );

        System.out.println("Status: Passed");
        System.out.println();
    }

    public static void main(String[] args) {

        System.out.println(
            "Exercise 6.7 - Binary Tree Traversal Numbering"
        );

        System.out.println(
            "============================================="
        );

        System.out.println();

        testEmptyTree();
        testSingleNode();

        System.out.println();

        testFigure610();

        System.out.println("Large Tree Performance Tests");
        System.out.println("============================");

        int[] sizes = {
            10000,
            20000,
            40000,
            80000,
            160000
        };

        for (int n : sizes) {
            testLargeTree(n);
        }

        System.out.println("All 8 tests passed.");
    }
}
