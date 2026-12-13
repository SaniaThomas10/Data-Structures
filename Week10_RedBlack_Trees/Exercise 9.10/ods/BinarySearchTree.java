
package ods;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class BinarySearchTree<
        Node extends BinarySearchTree.BSTNode<Node, T>, T>
        extends BinaryTree<Node> implements SSet<T> {

    public static class BSTNode<
            Node extends BSTNode<Node, T>, T>
            extends BinaryTree.BTNode<Node> {

        T x;
    }

    protected Comparator<T> c;
    protected int n;

    public BinarySearchTree(
            Node sampleNode, Node nil, Comparator<T> c) {

        super(sampleNode, nil);
        this.c = c;
    }

    public BinarySearchTree(
            Node sampleNode, Comparator<T> c) {

        super(sampleNode);
        this.c = c;
    }

    public BinarySearchTree(Node sampleNode) {
        this(sampleNode, new DefaultComparator<T>());
    }

    protected Node newNode(T x) {

        Node u = super.newNode();
        u.x = x;

        return u;
    }

    public int size() {
        return n;
    }

    public Comparator<T> comparator() {
        return c;
    }

    public void clear() {
        r = nil;
        n = 0;
    }

    protected Node findLast(T x) {

        Node w = r;
        Node prev = nil;

        while (w != nil) {

            prev = w;
            int comp = c.compare(x, w.x);

            if (comp < 0) {
                w = w.left;
            } else if (comp > 0) {
                w = w.right;
            } else {
                return w;
            }
        }

        return prev;
    }

    protected Node findGENode(T x) {

        Node w = r;
        Node z = nil;

        while (w != nil) {

            int comp = c.compare(x, w.x);

            if (comp < 0) {
                z = w;
                w = w.left;
            } else if (comp > 0) {
                w = w.right;
            } else {
                return w;
            }
        }

        return z;
    }

    public T find(T x) {

        Node u = findGENode(x);

        return u == nil ? null : u.x;
    }

    public boolean add(T x) {
        return add(newNode(x));
    }

    protected boolean add(Node u) {

        Node p = findLast(u.x);

        return addChild(p, u);
    }

    protected boolean addChild(Node p, Node u) {

        if (p == nil) {

            r = u;

        } else {

            int comp = c.compare(u.x, p.x);

            if (comp < 0) {
                p.left = u;
            } else if (comp > 0) {
                p.right = u;
            } else {
                return false;
            }

            u.parent = p;
        }

        n++;

        return true;
    }

    protected void splice(Node u) {

        Node s;
        Node p;

        if (u.left != nil) {
            s = u.left;
        } else {
            s = u.right;
        }

        if (u == r) {

            r = s;
            p = nil;

        } else {

            p = u.parent;

            if (p.left == u) {
                p.left = s;
            } else {
                p.right = s;
            }
        }

        if (s != nil) {
            s.parent = p;
        }

        n--;
    }

    public boolean remove(T x) {

        Node u = findLast(x);

        if (u == nil || c.compare(u.x, x) != 0) {
            return false;
        }

        remove(u);

        return true;
    }

    protected void remove(Node u) {

        if (u.left == nil || u.right == nil) {

            splice(u);

        } else {

            Node w = u.right;

            while (w.left != nil) {
                w = w.left;
            }

            u.x = w.x;

            splice(w);
        }
    }

    protected void rotateLeft(Node u) {

        Node w = u.right;

        w.parent = u.parent;

        if (w.parent != nil) {

            if (w.parent.left == u) {
                w.parent.left = w;
            } else {
                w.parent.right = w;
            }
        }

        u.right = w.left;

        if (u.right != nil) {
            u.right.parent = u;
        }

        u.parent = w;
        w.left = u;

        if (u == r) {
            r = w;
            r.parent = nil;
        }
    }

    protected void rotateRight(Node u) {

        Node w = u.left;

        w.parent = u.parent;

        if (w.parent != nil) {

            if (w.parent.left == u) {
                w.parent.left = w;
            } else {
                w.parent.right = w;
            }
        }

        u.left = w.right;

        if (u.left != nil) {
            u.left.parent = u;
        }

        u.parent = w;
        w.right = u;

        if (u == r) {
            r = w;
            r.parent = nil;
        }
    }

    public Iterator<T> iterator() {
        return makeIterator(firstNode());
    }

    public Iterator<T> iterator(T x) {
        return makeIterator(findGENode(x));
    }

    private Iterator<T> makeIterator(Node start) {

        return new Iterator<T>() {

            Node current = start;

            public boolean hasNext() {
                return current != nil;
            }

            public T next() {

                if (!hasNext()) {
                    throw new NoSuchElementException();
                }

                T x = current.x;
                current = nextNode(current);

                return x;
            }
        };
    }
}
