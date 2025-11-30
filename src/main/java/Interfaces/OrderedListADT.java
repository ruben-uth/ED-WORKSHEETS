// ficha 5
package Interfaces;

/**
 *
 * @author ruben
 */
public interface OrderedListADT<T extends Comparable<? super T>> extends ListADT<T> {

    void add(T element);
}
