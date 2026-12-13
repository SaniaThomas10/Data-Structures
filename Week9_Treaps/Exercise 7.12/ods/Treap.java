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

    // Stores the two roots produced by a split
    protected static class SplitResult<T> {

        Node<T> left;
        Node<T> right;

        SplitResult(Node<T> left, Node<T> right) {
            this.left = left;
            this.right = right;
        }
    }

    public Treap(Comparator<T> c) {
        super(new Node<T>(), c);
        rand = new Random();
    }

    public Treap() {
        this(new DefaultComparator<T>());
    }

    protected int subtreeSize(Node<T> u) {
        return u == nil ? 0 : u.subtreeSize;
    }

    protected void updateSize(Node<T> u) {
        if (u != nil) {
            u.subtreeSize = 1
                    + subtreeSize(u.left)
                    + subtreeSize(u.right);
        }
    }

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

    // Exercise 7.10: Return the key with rank i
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

    // Exercise 7.12: Recursively split the tree
    protected SplitResult<T> splitNodes(
            Node<T> u, T x) {

        // Empty subtree
        if (u == nil) {
            return new SplitResult<T>(nil, nil);
        }

        // Current key belongs in the original Treap
        if (c.compare(u.x, x) <= 0) {

            SplitResult<T> result =
                    splitNodes(u.right, x);

            u.right = result.left;

            if (u.right != nil) {
                u.right.parent = u;
            }

            updateSize(u);

            u.parent = nil;

            return new SplitResult<T>(
                    u, result.right);

        } else {

            // Current key belongs in the new Treap
            SplitResult<T> result =
                    splitNodes(u.left, x);

            u.left = result.right;

            if (u.left != nil) {
                u.left.parent = u;
            }

            updateSize(u);

            u.parent = nil;

            return new SplitResult<T>(
                    result.left, u);
        }
    }

    // Remove all keys greater than x and return
    // a new Treap containing those keys
    public Treap<T> split(T x) {

        Treap<T> second = new Treap<T>(c);

        SplitResult<T> result = splitNodes(r, x);

        // Original Treap contains keys <= x
        r = result.left;

        if (r != nil) {
            r.parent = nil;
        }

        n = subtreeSize(r);

        // Second Treap contains keys > x
        second.r = result.right;

        if (second.r != nil) {
            second.r.parent = second.nil;
        }

        second.n = subtreeSize(second.r);

        return second;
    }
}