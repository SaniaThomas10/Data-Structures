
package ods;

import java.util.Comparator;
import java.util.Iterator;

public interface SSet<T> extends Iterable<T> {

    int size();

    boolean add(T x);

    boolean remove(T x);

    T find(T x);

    void clear();

    Comparator<T> comparator();

    Iterator<T> iterator();

    Iterator<T> iterator(T x);
}
