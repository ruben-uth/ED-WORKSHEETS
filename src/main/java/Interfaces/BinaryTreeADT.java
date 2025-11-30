package Interfaces;

import java.util.Iterator;

/**
 *
 * @author ruben
 */
public interface BinaryTreeADT<T> {

    public T getRoot();

    public String toString();

    public boolean isEmpty();

    public int size();

    public boolean contains(T targetElement);

    public T find(T targetElement);

    public Iterator<T> iteratorInOrder();

    public Iterator<T> iteratorPreOrder();

    public Iterator<T> iteratorPostOrder();

    public Iterator<T> iteratorLevelOrder();
}
