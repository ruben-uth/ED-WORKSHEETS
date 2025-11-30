//ficha 5
package Classes;

import Interfaces.OrderedListADT;
import Exceptions.EmptyCollectionException;
import Exceptions.ElementNotFoundException;
import Exceptions.NoNextElementException;

import java.util.Iterator;
import java.util.ConcurrentModificationException;

/**
 *
 * @author ruben
 */
public class ArrayOrderedList<T extends Comparable<? super T>> implements OrderedListADT<T> {

    private static final int CAPACITY = 10;

    private T[] elements;
    private int size;
    protected int modCount;

    public ArrayOrderedList() {
        this(CAPACITY);
    }

    public ArrayOrderedList(int initialSize) {
        if (initialSize <= 0) {
            throw new IllegalArgumentException("Capacity must be > 0");
        }

        this.size = 0;
        this.elements = (T[]) new Comparable[initialSize];
        this.modCount = 0;
    }

    //--------------------
    @Override
    public void add(T element) {
        if (element == null) {
            throw new IllegalArgumentException("error - null element provided");
        }

        if (this.size == this.elements.length) {
            expand();
        }

        int index = 0;
        while (index < size && elements[index].compareTo(element) <= 0) {
            index++;
        }

        for (int i = size; i > index; i--) {
            elements[i] = elements[i - 1];
        }

        elements[index] = element;
        size++;
        modCount++;
    }

    @Override
    public T removeFirst() {
        checkNotEmpty();
        T result = elements[0];
        shiftLeftFrom(0);
        modCount++;
        return result;
    }

    @Override
    public T removeLast() {
        checkNotEmpty();
        T result = elements[size - 1];
        elements[--size] = null;
        modCount++;
        return result;
    }

    @Override
    public T remove(T element) {
        if (element == null) {
            throw new IllegalArgumentException("Element cannot be empty.");
        }
        checkNotEmpty();

        int index = indexOf(element);
        if (index == -1) {
            throw new ElementNotFoundException("ELement not found: " + element);
        }

        T result = elements[index];
        shiftLeftFrom(index);
        modCount++;
        return result;
    }

    @Override
    public T first() {
        checkNotEmpty();
        return elements[0];
    }

    @Override
    public T last() {
        checkNotEmpty();
        return elements[size - 1];
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean contains(T target) {
        if (target == null) {
            return false;
        }

        for (int i = 0; i < size; i++) {
            if (elements[i].equals(target)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public Iterator<T> iterator() {
        return new ArrayIterator();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            sb.append(elements[i]);
            if (i < size - 1) {
                sb.append(", ");
            }
        }
        return sb.append("]").toString();
    }

    private void expand() {
        T[] temp = (T[]) new Comparable[this.elements.length * 2];
        for (int i = 0; i < this.size; i++) {
            temp[i] = this.elements[i];
        }
        this.elements = temp;
    }

    public void shiftLeftFrom(int startIndex) {
        for (int i = startIndex; i < size - 1; i++) {
            elements[i] = elements[i + 1];
        }

        elements[--size] = null;
    }

    private void checkNotEmpty() {
        if (size == 0) {
            throw new EmptyCollectionException("List is Empty");
        }
    }

    private int indexOf(T element) {
        for (int i = 0; i < size; i++) {
            if (elements[i].equals(element)) {
                return i;
            }
        }
        return -1;
    }

    private class ArrayIterator implements Iterator<T> {

        private int cursor;
        private int expectedModCount;
        private int lastReturned = -1;
        private boolean okToRemove;

        public ArrayIterator() {
            this.cursor = 0;
            this.expectedModCount = modCount;
            this.okToRemove = false;
        }

        private void checkModCount() {
            if (expectedModCount != modCount) {
                throw new ConcurrentModificationException("collection was modfied while iterating");
            }
        }

        @Override
        public boolean hasNext() {
            checkModCount();
            return cursor < size;
        }

        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoNextElementException("No more elements in iterator");
            }
            lastReturned = cursor;
            okToRemove = true;
            return elements[cursor++];
        }

        @Override
        public void remove() {
            checkModCount();

            if (!okToRemove || lastReturned < 0) {
                throw new IllegalStateException("remove has an invalid next");
            }

            for (int i = lastReturned; i < size - 1; i++) {
                elements[i] = elements[i + 1];
            }

            elements[size - 1] = null;

            size--;
            modCount++;
            expectedModCount++;

            cursor = lastReturned;

            okToRemove = false;
            lastReturned = -1;
        }
    }
}
