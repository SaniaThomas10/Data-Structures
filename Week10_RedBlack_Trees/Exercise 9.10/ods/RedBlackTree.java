
package ods;

import java.util.Comparator;

public class RedBlackTree<T>
        extends BinarySearchTree<RedBlackTree.Node<T>, T>
        implements SSet<T> {

    protected static class Node<T>
            extends BinarySearchTree.BSTNode<Node<T>, T> {

        byte colour;
    }

    static byte red = 0;
    static byte black = 1;

    public RedBlackTree(Comparator<T> c) {

        super(new Node<T>(), new Node<T>(), c);

        nil.colour = black;
    }

    public RedBlackTree() {
        this(new DefaultComparator<T>());
    }

    protected void pushBlack(Node<T> u) {

        u.colour--;
        u.left.colour++;
        u.right.colour++;
    }

    protected void pullBlack(Node<T> u) {

        u.colour++;
        u.left.colour--;
        u.right.colour--;
    }

    protected void flipLeft(Node<T> u) {

        swapColors(u, u.right);
        rotateLeft(u);
    }

    protected void flipRight(Node<T> u) {

        swapColors(u, u.left);
        rotateRight(u);
    }

    protected void swapColors(Node<T> u, Node<T> w) {

        byte tmp = u.colour;

        u.colour = w.colour;
        w.colour = tmp;
    }

    public boolean add(T x) {

        Node<T> u = newNode(x);

        u.colour = red;

        boolean added = add(u);

        if (added) {
            addFixup(u);
        }

        return added;
    }

    protected void addFixup(Node<T> u) {

        while (u.colour == red) {

            if (u == r) {

                u.colour = black;

                return;
            }

            Node<T> w = u.parent;

            if (w.left.colour == black) {

                flipLeft(w);

                u = w;
                w = u.parent;
            }

            if (w.colour == black) {
                return;
            }

            Node<T> g = w.parent;

            if (g.right.colour == black) {

                flipRight(g);

                return;

            } else {

                pushBlack(g);
                u = g;
            }
        }
    }

    public boolean remove(T x) {

        Node<T> u = findLast(x);

        if (u == nil || c.compare(u.x, x) != 0) {
            return false;
        }

        Node<T> w = u.right;

        if (w == nil) {

            w = u;
            u = w.left;

        } else {

            while (w.left != nil) {
                w = w.left;
            }

            u.x = w.x;
            u = w.right;
        }

        splice(w);

        u.colour += w.colour;
        u.parent = w.parent;

        removeFixup(u);

        return true;
    }

    protected void removeFixup(Node<T> u) {

        while (u.colour > black) {

            if (u == r) {

                u.colour = black;

            } else if (u.parent.left.colour == red) {

                u = removeFixupCase1(u);

            } else if (u == u.parent.left) {

                u = removeFixupCase2(u);

            } else {

                u = removeFixupCase3(u);
            }
        }

        if (u != r) {

            Node<T> w = u.parent;

            if (w.right.colour == red &&
                    w.left.colour == black) {

                flipLeft(w);
            }
        }
    }

    protected Node<T> removeFixupCase1(Node<T> u) {

        flipRight(u.parent);

        return u;
    }

    protected Node<T> removeFixupCase2(Node<T> u) {

        Node<T> w = u.parent;
        Node<T> v = w.right;

        pullBlack(w);
        flipLeft(w);

        Node<T> q = w.right;

        if (q.colour == red) {

            rotateLeft(w);
            flipRight(v);
            pushBlack(q);

            if (v.right.colour == red) {
                flipLeft(v);
            }

            return q;

        } else {

            return v;
        }
    }

    protected Node<T> removeFixupCase3(Node<T> u) {

        Node<T> w = u.parent;
        Node<T> v = w.left;

        pullBlack(w);
        flipRight(w);

        Node<T> q = w.left;

        if (q.colour == red) {

            rotateRight(w);
            flipLeft(v);
            pushBlack(q);

            return q;

        } else {

            if (v.left.colour == red) {

                pushBlack(v);

                return v;

            } else {

                flipLeft(v);

                return w;
            }
        }
    }

    protected void verify() {

        if (size(r) != n) {
            throw new AssertionError("Incorrect size");
        }

        verify(r);
    }

    protected int verify(Node<T> u) {

        if (u == nil) {
            return u.colour;
        }

        if (u.colour < red || u.colour > black) {
            throw new AssertionError("Invalid colour");
        }

        if (u.colour == red) {

            if (u.left.colour == red ||
                    u.right.colour == red) {

                throw new AssertionError("Red-red violation");
            }
        }

        if (u.right.colour == red &&
                u.left.colour != red) {

            throw new AssertionError(
                    "Left-leaning property violated");
        }

        int dl = verify(u.left);
        int dr = verify(u.right);

        if (dl != dr) {

            throw new AssertionError(
                    "Black-height property violated");
        }

        return dl + u.colour;
    }
}
