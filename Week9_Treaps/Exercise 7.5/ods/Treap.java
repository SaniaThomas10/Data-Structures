package ods;

import java.util.Comparator;
import java.util.Random;

public class Treap<T> extends
        BinarySearchTree<Treap.Node<T>, T> implements SSet<T> {

    Random rand;

    protected long totalRotations = 0;
    protected int lastRotations = 0;

    protected static class Node<T> extends
            BinarySearchTree.BSTNode<Node<T>, T> {
        int p;
    }

    public Treap(Comparator<T> c) {
        super(new Node<T>(), c);
        rand = new Random();
    }

    public Treap() {
        this(new DefaultComparator<T>());
    }

    public boolean add(T x) {
        lastRotations = 0;

        Node<T> u = newNode();
        u.x = x;
        u.p = rand.nextInt();

        if (super.add(u)) {
            lastRotations = bubbleUp(u);
            totalRotations += lastRotations;
            return true;
        }

        return false;
    }

    // Returns the number of rotations performed
    protected int bubbleUp(Node<T> u) {
        int rotations = 0;

        while (u.parent != nil && u.parent.p > u.p) {
            if (u.parent.right == u) {
                rotateLeft(u.parent);
            } else {
                rotateRight(u.parent);
            }

            rotations++;
        }

        if (u.parent == nil) {
            r = u;
        }

        return rotations;
    }

    public long getTotalRotations() {
        return totalRotations;
    }

    public int getLastRotations() {
        return lastRotations;
    }

    public boolean remove(T x) {
        Node<T> u = findLast(x);

        if (u != nil && c.compare(u.x, x) == 0) {
            trickleDown(u);
            splice(u);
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
}