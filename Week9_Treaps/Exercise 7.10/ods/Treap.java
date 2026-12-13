package ods;

import java.util.Comparator;
import java.util.Random;

public class Treap<T> extends
        BinarySearchTree<Treap.Node<T>, T> implements SSet<T> {

    Random rand;

    protected static class Node<T> extends
            BinarySearchTree.BSTNode<Node<T>, T> {

        int p;
        int subtreeSize = 1;
    }

    public Treap(Comparator<T> c) {
        super(new Node<T>(), c);
        rand = new Random();
    }

    public Treap() {
        this(new DefaultComparator<T>());
    }

    // Return the size of a subtree
    protected int subtreeSize(Node<T> u) {
        return u == nil ? 0 : u.subtreeSize;
    }

    // Update the size of a node's subtree
    protected void updateSize(Node<T> u) {
        if (u != nil) {
            u.subtreeSize = 1
                    + subtreeSize(u.left)
                    + subtreeSize(u.right);
        }
    }

    // Update subtree sizes up to the root
    protected void updateAncestors(Node<T> u) {
        while (u != nil) {
            updateSize(u);
            u = u.parent;
        }
    }

    @Override
    protected void rotateLeft(Node<T> u) {
        super.rotateLeft(u);

        updateSize(u);
        updateSize(u.parent);
    }

    @Override
    protected void rotateRight(Node<T> u) {
        super.rotateRight(u);

        updateSize(u);
        updateSize(u.parent);
    }

    public boolean add(T x) {
        Node<T> u = newNode();

        u.x = x;
        u.p = rand.nextInt();
        u.subtreeSize = 1;

        if (super.add(u)) {
            updateAncestors(u);
            bubbleUp(u);
            return true;
        }

        return false;
    }

    protected void bubbleUp(Node<T> u) {
        while (u.parent != nil && u.parent.p > u.p) {
            if (u.parent.right == u) {
                rotateLeft(u.parent);
            } else {
                rotateRight(u.parent);
            }
        }

        if (u.parent == nil) {
            r = u;
        }
    }

    public boolean remove(T x) {
        Node<T> u = findLast(x);

        if (u != nil && c.compare(u.x, x) == 0) {

            trickleDown(u);

            Node<T> parent = u.parent;

            splice(u);

            updateAncestors(parent);

            return true;
        }

        return false;
    }

    protected void trickleDown(Node<T> u) {
        while (u.left != nil || u.right != nil) {

            if (u.left == nil) {
                rotateLeft(u);
            } else if (u.right == nil) {
                rotateRight(u);
            } else if (u.left.p < u.right.p) {
                rotateRight(u);
            } else {
                rotateLeft(u);
            }

            if (r == u) {
                r = u.parent;
            }
        }
    }

    // Return the key with rank i
    public T get(int i) {

        if (i < 0 || i >= size()) {
            throw new IndexOutOfBoundsException(
                    "Invalid rank: " + i);
        }

        Node<T> u = r;

        while (u != nil) {

            int leftSize = subtreeSize(u.left);

            if (i < leftSize) {

                u = u.left;

            } else if (i == leftSize) {

                return u.x;

            } else {

                i = i - leftSize - 1;
                u = u.right;
            }
        }

        throw new IllegalStateException(
                "Invalid subtree sizes");
    }
}