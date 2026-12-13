
package ods;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

/**
 * An implementation of binary trees
 * @author morin
 */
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
        this.sampleNode = sampleNode;
    }

    @SuppressWarnings({"unchecked"})
    protected Node newNode() {
        try {
            Node u = (Node) sampleNode.getClass().newInstance();
            u.parent = u.left = u.right = nil;
            return u;
        } catch (Exception e) {
            return null;
        }
    }

    public int depth(Node u) {
        int d = 0;

        while (u != r) {
            u = u.parent;
            d++;
        }

        return d;
    }

    public int size() {
        return size(r);
    }

    // Original recursive method
    protected int size(Node u) {
        if (u == nil)
            return 0;

        return 1 + size(u.left) + size(u.right);
    }

    // Original non-recursive method for the entire tree
    public int size2() {
        Node u = r, prev = nil, next;
        int n = 0;

        while (u != nil) {
            if (prev == u.parent) {
                n++;

                if (u.left != nil)
                    next = u.left;
                else if (u.right != nil)
                    next = u.right;
                else
                    next = u.parent;

            } else if (prev == u.left) {
                if (u.right != nil)
                    next = u.right;
                else
                    next = u.parent;

            } else {
                next = u.parent;
            }

            prev = u;
            u = next;
        }

        return n;
    }

    // Exercise 6.4
    // Non-recursive method for computing subtree size
    public int size2(Node u) {
        if (u == nil)
            return 0;

        Stack<Node> stack = new Stack<>();
        stack.push(u);

        int count = 0;

        while (!stack.isEmpty()) {
            Node current = stack.pop();
            count++;

            if (current.left != nil)
                stack.push(current.left);

            if (current.right != nil)
                stack.push(current.right);
        }

        return count;
    }

    public int height() {
        return height(r);
    }

    protected int height(Node u) {
        if (u == nil)
            return -1;

        return 1 + Math.max(height(u.left), height(u.right));
    }

    public boolean isEmpty() {
        return r == nil;
    }

    public void clear() {
        r = nil;
    }

    public void traverse(Node u) {
        if (u == nil)
            return;

        traverse(u.left);
        traverse(u.right);
    }

    public void traverse2() {
        Node u = r, prev = nil, next;

        while (u != nil) {
            if (prev == u.parent) {
                if (u.left != nil)
                    next = u.left;
                else if (u.right != nil)
                    next = u.right;
                else
                    next = u.parent;

            } else if (prev == u.left) {
                if (u.right != nil)
                    next = u.right;
                else
                    next = u.parent;

            } else {
                next = u.parent;
            }

            prev = u;
            u = next;
        }
    }

    public void bfTraverse() {
        Queue<Node> q = new LinkedList<Node>();

        if (r != nil)
            q.add(r);

        while (!q.isEmpty()) {
            Node u = q.remove();

            if (u.left != nil)
                q.add(u.left);

            if (u.right != nil)
                q.add(u.right);
        }
    }

    public Node firstNode() {
        Node w = r;

        if (w == nil)
            return nil;

        while (w.left != nil)
            w = w.left;

        return w;
    }

    public Node nextNode(Node w) {
        if (w.right != nil) {
            w = w.right;

            while (w.left != nil)
                w = w.left;

        } else {
            while (w.parent != nil && w.parent.left != w)
                w = w.parent;

            w = w.parent;
        }

        return w;
    }
}
