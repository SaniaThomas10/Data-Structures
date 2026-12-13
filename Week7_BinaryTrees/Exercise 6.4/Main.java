
import ods.BinaryTree;

public class Main {

    public static class Node extends BinaryTree.BTNode<Node> {

        int value;

        Node(int value) {
            this.value = value;
        }
    }

    static class TestTree extends BinaryTree<Node> {

        TestTree() {
            super(new Node(0), null);
        }

        void setRoot(Node root) {
            r = root;
        }

        void test(String label, Node u, int expected) {

            int recursive = size(u);
            int iterative = size2(u);

            System.out.printf(
                "%s: recursive = %d, non-recursive = %d%n",
                label, recursive, iterative
            );

            if (recursive != expected || iterative != expected)
                throw new AssertionError(label);
        }
    }

    public static void main(String[] args) {

        TestTree tree = new TestTree();

        // Test an empty tree
        tree.test("Empty tree", null, 0);

        // Test a single node
        Node root = new Node(8);
        tree.setRoot(root);

        tree.test("Single node", root, 1);

        // Construct the binary tree
        root.left = new Node(4);
        root.right = new Node(12);

        root.left.parent = root;
        root.right.parent = root;

        root.left.left = new Node(2);
        root.left.right = new Node(6);

        root.left.left.parent = root.left;
        root.left.right.parent = root.left;

        root.right.right = new Node(14);
        root.right.right.parent = root.right;

        // Test the entire tree
        tree.test("Full tree", root, 6);

        // Test individual subtrees
        tree.test("Left subtree", root.left, 3);
        tree.test("Right subtree", root.right, 2);

        // Test a leaf node
        tree.test("Leaf", root.left.left, 1);

        System.out.println("All tests passed.");
    }
}
