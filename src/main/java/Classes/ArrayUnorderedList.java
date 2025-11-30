package Classes;

import Exceptions.*;
import Interfaces.UnorderedListADT;
import java.util.ConcurrentModificationException;

import java.util.Iterator;

;

/**
 *
 * @author ruben
 */
public class ArrayUnorderedList<T> implements UnorderedListADT<T> {

    private static final int DEFAULT_CAPACITY = 10;
    private static final int FACTOR = 2;

    private T[] elements;
    private int size;
    protected int modCount;

    public ArrayUnorderedList() {
        this(DEFAULT_CAPACITY);
    }

    public ArrayUnorderedList(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("capacity must be > 0");
        }

        this.elements = (T[]) new Object[capacity];
        this.size = 0;
        this.modCount = 0;
    }

    //----------------------------------------
    @Override
    public void addToFront(T element) {
        if (element == null) {
            throw new IllegalArgumentException("Null elements are not allowed");
        }

        if (size == elements.length) {
            expand();
        }

        for (int i = size; i > 0; i--) {
            elements[i] = elements[i - 1];
        }

        elements[0] = element;
        size++;
        modCount++;
    }

    @Override
    public void addToRear(T element) {
        if (element == null) {
            throw new IllegalArgumentException("Null elements are not allowed");
        }

        if (size == elements.length) {
            expand();
        }

        elements[size] = element;
        size++;
        modCount++;
    }

    @Override
    public void addAfter(T element, T target) {
        if (element == null) {
            throw new IllegalArgumentException("Null elements are not allowed");
        }

        if (isEmpty()) {
            throw new EmptyCollectionException("list is empty");
        }

        int index = indexOf(target);
        if (index == -1) {
            throw new ElementNotFoundException("Target not found: " + target);
        }

        if (size == elements.length) {
            expand();
        }

        for (int i = size; i > index + 1; i--) {
            elements[i] = elements[i - 1];
        }

        elements[index + 1] = element;
        size++;
        modCount++;
    }

    //------------------------------
    @Override
    public T removeFirst() {
        checkNotEmpty();
        T result = elements[0];

        for (int i = 0; i < size - 1; i++) {
            elements[i] = elements[i + 1];
        }

        elements[--size] = null;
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
            throw new IllegalArgumentException("Null elements are not allowed");
        }

        checkNotEmpty();

        int index = indexOf(element);
        if (index == -1) {
            throw new ElementNotFoundException("Element not found: " + element);
        }

        T result = elements[index];
        for (int i = index; i < size - 1; i++) {
            elements[i] = elements[i + 1];
        }

        elements[--size] = null;
        modCount++;
        return result;
    }

    @Override
    public T first() {
        return elements[0];
    }

    @Override
    public T last() {
        return elements[size - 1];
    }

    @Override
    public boolean contains(T target) {
        return indexOf(target) != -1;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public Iterator<T> iterator() {
        return new ArrayUnorderedIterator();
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

    //-----------------------------------------
    private void checkNotEmpty() {
        if (size == 0) {
            throw new EmptyCollectionException("List ins empty");
        }
    }

    private int indexOf(T target) {
        for (int i = 0; i < size; i++) {
            if ((elements[i] == null && target == null) || (elements[i] != null && elements[i].equals(target))) {
                return i;
            }
        }
        return -1;
    }

    private void expand() {
        T[] temp = (T[]) new Object[this.elements.length * FACTOR];
        for (int i = 0; i < this.size; i++) {
            temp[i] = elements[i];
        }

        this.elements = temp;
    }

    private class ArrayUnorderedIterator implements Iterator<T> {

        private int cursor;
        private int lastReturned = -1;
        private int expectedModCount;
        private boolean okToRemove;

        public ArrayUnorderedIterator() {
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
