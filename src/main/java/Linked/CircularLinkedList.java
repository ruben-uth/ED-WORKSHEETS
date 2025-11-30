package Linked;

import Exceptions.EmptyCollectionException;
import Exceptions.ElementNotFoundException;
import Exceptions.NoNextElementException;
import Interfaces.ListADT;
import Classes.LinearNode;
import java.util.ConcurrentModificationException;

import java.util.Iterator;

/**
 *
 * @author ruben
 */
// --------------- FICHA 6 - EX 4
public class CircularLinkedList<T> implements ListADT<T> {

    private LinearNode<T> tail;
    private int size;
    protected int modCount;

    public CircularLinkedList() {
        this.tail = null;
        this.size = 0;
        this.modCount = 0;
    }

    // ------------------ LIST ADT METHODS
    @Override
    public T removeFirst() {
        checkNotEmpty();

        LinearNode<T> head = getHead();
        T result = head.getValue();

        if (size == 1) {
            tail = null;
        } else {
            LinearNode<T> newHead = head.getNext();
            tail.setNext(newHead);
        }

        size--;
        modCount++;
        return result;
    }

    @Override
    public T removeLast() {
        checkNotEmpty();

        LinearNode<T> head = getHead();
        T result = tail.getValue();

        if (size == 1) {
            tail = null;
        } else {
            LinearNode<T> current = head;
            while (current.getNext() != null) {
                current = current.getNext();
            }
            current.setNext(head);
            tail = current;
        }

        size--;
        modCount++;
        return result;
    }

    @Override
    public T remove(T element) {
        checkNotEmpty();

        LinearNode<T> head = getHead();
        LinearNode<T> current = head;
        LinearNode<T> prev = tail;

        boolean found = false;
        int visited = 0;

        while (visited < size && !found) {
            T value = current.getValue();
            if ((value == null && element == null) || (value != null && value.equals(element))) {
                found = true;
            } else {
                prev = current;
                current = current.getNext();
                visited++;
            }
        }

        if (!found) {
            throw new ElementNotFoundException("Element not found: " + element);
        }

        if (size == 1) {
            tail = null;
        } else {
            prev.setNext(current.getNext());
            if (current == tail) {
                tail = prev;
            }
        }

        size--;
        modCount++;
        return current.getValue();
    }

    @Override
    public T first() {
        checkNotEmpty();
        return getHead().getValue();
    }

    @Override
    public T last() {
        checkNotEmpty();
        return tail.getValue();
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean contains(T target) {
        if (isEmpty()) {
            return false;
        }

        LinearNode<T> current = getHead();
        int visited = 0;

        while (visited < size) {
            T value = current.getValue();
            if ((value == null && target == null) || (value != null && value.equals(target))) {
                return true;
            }
            current = current.getNext();
            visited++;
        }

        return false;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public Iterator<T> iterator() {
        return new CircularIterator();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");

        if (!isEmpty()) {
            LinearNode<T> current = getHead();
            int visited = 0;
            while (visited < size) {
                sb.append(current.getValue());
                current = current.getNext();
                visited++;
                if (visited < size) {
                    sb.append(", ");
                }
            }
        }

        return sb.append("]").toString();
    }

    // ------------------ HELPERS
    private void checkNotEmpty() {
        if (isEmpty()) {
            throw new EmptyCollectionException("List is empty");
        }
    }

    private LinearNode<T> getHead() {
        if (tail == null) {
            return null;
        }

        return tail.getNext();
    }

    // ------------------ ADD TO FRON - REAR
    public void addToFront(T element) {
        LinearNode<T> newNode = new LinearNode<>(element);

        if (isEmpty()) {
            tail = newNode;
            tail.setNext(tail);
        } else {
            LinearNode<T> head = getHead();
            newNode.setNext(head);
            tail.setNext(newNode);
        }

        size++;
    }

    public void addToRear(T element) {
        LinearNode<T> newNode = new LinearNode<>(element);

        if (isEmpty()) {
            tail = newNode;
            tail.setNext(tail);
        } else {
            LinearNode<T> head = getHead();
            newNode.setNext(head);
            tail.setNext(newNode);
            tail = newNode;
        }

        size++;
    }

    //-----------------------------------------------------------------------------
    private class CircularIterator implements Iterator<T> {

        private LinearNode<T> current;
        private LinearNode<T> lastReturned;
        private int visited;
        private int expectedModCount;
        private boolean okToRemove;

        public CircularIterator() {
            this.current = getHead();
            this.lastReturned = null;
            this.visited = 0;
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
            return visited < size;
        }

        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoNextElementException("No more elements in iterator");
            }

            lastReturned = current;
            T value = current.getValue();
            current = current.getNext();
            visited++;

            okToRemove = true;
            return value;
        }

        @Override
        public void remove() {
            if (!okToRemove || lastReturned == null) {
                throw new IllegalStateException("Remove with a non valid next");
            }

            T valueToRemove = lastReturned.getValue();

            CircularLinkedList.this.remove(valueToRemove);

            expectedModCount++;
            okToRemove = false;
            lastReturned = null;

            visited--;
        }
    }
}
