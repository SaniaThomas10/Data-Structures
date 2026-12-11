
package ods;

import java.util.AbstractSequentialList;
import java.util.ListIterator;
import java.util.Comparator;

public class DLList<T> extends AbstractSequentialList<T> {

    class Node {
        T x;
        Node prev, next;
    }

    int n;

    protected Node dummy;

    public DLList() {
        dummy = new Node();
        dummy.next = dummy;
        dummy.prev = dummy;
        n = 0;
    }

    protected Node addBefore(Node w, T x) {
        Node u = new Node();

        u.x = x;
        u.prev = w.prev;
        u.next = w;

        u.next.prev = u;
        u.prev.next = u;

        n++;

        return u;
    }

    protected void remove(Node w) {
        w.prev.next = w.next;
        w.next.prev = w.prev;

        n--;
    }

    protected Node getNode(int i) {

        Node p = null;

        if (i < n / 2) {

            p = dummy.next;

            for (int j = 0; j < i; j++) {
                p = p.next;
            }

        } else {

            p = dummy;

            for (int j = n; j > i; j--) {
                p = p.prev;
            }
        }

        return p;
    }

    // Corrected to allow empty lists and end iterators
    public ListIterator<T> listIterator(int i) {

        if (i < 0 || i > n) {
            throw new IndexOutOfBoundsException();
        }

        return new Iterator(this, i);
    }

    public int size() {
        return n;
    }

    public boolean add(T x) {
        addBefore(dummy, x);
        return true;
    }

    public T remove(int i) {

        if (i < 0 || i > n - 1) {
            throw new IndexOutOfBoundsException();
        }

        Node w = getNode(i);

        remove(w);

        return w.x;
    }

    public void add(int i, T x) {

        if (i < 0 || i > n) {
            throw new IndexOutOfBoundsException();
        }

        addBefore(getNode(i), x);
    }

    public T get(int i) {

        if (i < 0 || i > n - 1) {
            throw new IndexOutOfBoundsException();
        }

        return getNode(i).x;
    }

    public T set(int i, T x) {

        if (i < 0 || i > n - 1) {
            throw new IndexOutOfBoundsException();
        }

        Node u = getNode(i);

        T y = u.x;

        u.x = x;

        return y;
    }

    public void clear() {
        dummy.next = dummy;
        dummy.prev = dummy;
        n = 0;
    }

    // ==========================================
    // Exercise 11.2: Merge-Sort Without Arrays
    // ==========================================

    @Override
    @SuppressWarnings("unchecked")
    public void sort(Comparator<? super T> c) {

        // Empty and single-element lists
        // are already sorted
        if (n < 2) {
            return;
        }

        // Use natural ordering if no comparator
        // is provided
        if (c == null) {
            c = (a, b) ->
                    ((Comparable<T>) a).compareTo(b);
        }

        // Disconnect the circular linked list
        // from the dummy node
        Node head = dummy.next;

        dummy.prev.next = null;
        head.prev = null;

        // Sort the linked list
        head = mergeSort(head, c);

        // Reconnect the first node
        dummy.next = head;
        head.prev = dummy;

        // Find the last node
        Node tail = head;

        while (tail.next != null) {
            tail = tail.next;
        }

        // Restore the circular linked list
        tail.next = dummy;
        dummy.prev = tail;
    }

    // Recursively divide the linked list
    private Node mergeSort(
            Node head, Comparator<? super T> c) {

        // Base case
        if (head == null || head.next == null) {
            return head;
        }

        Node slow = head;
        Node fast = head.next;

        // Find the middle of the list
        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;
        }

        // Divide the list into two halves
        Node right = slow.next;

        slow.next = null;
        right.prev = null;

        // Recursively sort both halves
        Node leftSorted = mergeSort(head, c);
        Node rightSorted = mergeSort(right, c);

        // Merge the sorted halves
        return merge(leftSorted, rightSorted, c);
    }

    // Merge two sorted linked lists
    private Node merge(
            Node a, Node b, Comparator<? super T> c) {

        Node head = null;
        Node tail = null;

        while (a != null || b != null) {

            Node u;

            // Select the smaller element
            // Select from the left when equal
            // to preserve stability
            if (b == null ||
                    (a != null &&
                    c.compare(a.x, b.x) <= 0)) {

                u = a;
                a = a.next;

            } else {

                u = b;
                b = b.next;
            }

            // Update the previous reference
            u.prev = tail;

            // Connect the selected node
            if (tail == null) {

                head = u;

            } else {

                tail.next = u;
            }

            tail = u;
        }

        if (tail != null) {
            tail.next = null;
        }

        return head;
    }

    // ==========================================
    // Original DLList Iterator
    // ==========================================

    class Iterator implements ListIterator<T> {

        DLList<T> l;

        Node p;

        Node last;

        int i;

        Iterator(DLList<T> il, int ii) {

            l = il;
            i = ii;
            p = l.getNode(i);
        }

        public boolean hasNext() {
            return p != dummy;
        }

        public T next() {

            T x = p.x;

            last = p;
            p = p.next;

            i++;

            return x;
        }

        public int nextIndex() {
            return i;
        }

        public boolean hasPrevious() {
            return p.prev != dummy;
        }

        public T previous() {

            p = p.prev;
            last = p;

            i--;

            return p.x;
        }

        public int previousIndex() {
            return i - 1;
        }

        public void add(T x) {
            DLList.this.addBefore(p, x);
        }

        public void set(T x) {
            last.x = x;
        }

        public void remove() {

            if (p == last) {
                p = p.next;
            }

            DLList.this.remove(last);
        }
    }
}
