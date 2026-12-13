
package ods;

public class BinaryTree<Node extends BinaryTree.BTNode<Node>> {

    public static class BTNode<Node extends BTNode<Node>> {
        public Node left;
        public Node right;
        public Node parent;
    }

    protected Node sampleNode;
    protected Node r;
    protected Node nil;

    public BinaryTree(Node sampleNode, Node nil) {
        this.sampleNode = sampleNode;
        this.nil = nil;
        r = nil;
    }

    public BinaryTree(Node sampleNode) {
        this(sampleNode, null);
    }

    @SuppressWarnings("unchecked")
    protected Node newNode() {
        try {
            Node u = (Node) sampleNode.getClass().newInstance();
            u.parent = u.left = u.right = nil;
            return u;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public int size() {
        return size(r);
    }

    protected int size(Node u) {
        if (u == nil) {
            return 0;
        }

        return 1 + size(u.left) + size(u.right);
    }

    public int height() {
        return height(r);
    }

    protected int height(Node u) {
        if (u == nil) {
            return -1;
        }

        return 1 + Math.max(height(u.left), height(u.right));
    }

    protected Node firstNode() {
        Node u = r;

        if (u == nil) {
            return nil;
        }

        while (u.left != nil) {
            u = u.left;
        }

        return u;
    }

    protected Node nextNode(Node u) {

        if (u.right != nil) {
            u = u.right;

            while (u.left != nil) {
                u = u.left;
            }

            return u;
        }

        while (u.parent != nil &&
                u.parent.right == u) {
            u = u.parent;
        }

        return u.parent;
    }
}
