//ficha 5
package Interfaces;

import java.util.Iterator;

/**
 *
 * @author ruben
 */
public interface ListADT<T> extends Iterable<T> {

    T removeFirst();

    T removeLast();

    T remove(T element);

    T first();

    T last();

    boolean isEmpty();
    
    boolean contains(T target);

    int size();

    Iterator<T> iterator();

    String toString();
}
