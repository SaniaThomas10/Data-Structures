
package ods;

public class NumberedBinaryTree
        extends BinaryTree<NumberedBinaryTree.Node> {

    // Node with additional traversal numbering fields
    public static class Node extends BinaryTree.BTNode<Node> {

        public int value;

        public int preOrder = -1;
        public int inOrder = -1;
        public int postOrder = -1;

        public Node() {
            this(0);
        }

        public Node(int value) {
            this.value = value;
        }
    }

    public NumberedBinaryTree() {
        super(new Node(), null);
    }

    public void setRoot(Node root) {
        r = root;

        if (r != null)
            r.parent = null;
    }

    public Node getRoot() {
        return r;
    }

    // Pre-order numbering
    // Root -> Left -> Right
    public void preOrderNumber() {
        preOrderNumber(r, 0);
    }

    private int preOrderNumber(Node u, int number) {

        if (u == nil)
            return number;

        u.preOrder = number++;

        number = preOrderNumber(u.left, number);
        number = preOrderNumber(u.right, number);

        return number;
    }

    // In-order numbering
    // Left -> Root -> Right
    public void inOrderNumber() {
        inOrderNumber(r, 0);
    }

    private int inOrderNumber(Node u, int number) {

        if (u == nil)
            return number;

        number = inOrderNumber(u.left, number);

        u.inOrder = number++;

        number = inOrderNumber(u.right, number);

        return number;
    }

    // Post-order numbering
    // Left -> Right -> Root
    public void postOrderNumbers() {
        postOrderNumbers(r, 0);
    }

    private int postOrderNumbers(Node u, int number) {

        if (u == nil)
            return number;

        number = postOrderNumbers(u.left, number);
        number = postOrderNumbers(u.right, number);

        u.postOrder = number++;

        return number;
    }
}
