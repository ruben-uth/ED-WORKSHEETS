package Linked;

import Classes.DoublyNode;

import Exceptions.*;

import Interfaces.UnorderedListADT;
import java.util.ConcurrentModificationException;

import java.util.Iterator;

/**
 *
 * @author ruben
 */
public class DoubleLinkedUnorderedList<T> implements UnorderedListADT<T> {

    private DoublyNode<T> head;
    private DoublyNode<T> tail;
    private int size;
    private int modCount;

    public DoubleLinkedUnorderedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
        this.modCount = 0;
    }

    //---------- mehods from UnorderedListADT
    @Override
    public void addToFront(T element) {
        if (element == null) {
            throw new IllegalArgumentException("Null elements are not allowed");
        }

        DoublyNode<T> newNode = new DoublyNode<>(element);

        if (isEmpty()) {
            head = tail = newNode;
        } else {
            newNode.setNext(head);
            head.setPrev(newNode);
            head = newNode;
        }

        size++;
        modCount++;
    }

    @Override
    public void addToRear(T element) {
        if (element == null) {
            throw new IllegalArgumentException("Null elements are not allowed");
        }

        DoublyNode<T> newNode = new DoublyNode<>(element);

        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail.setNext(newNode);
            newNode.setPrev(tail);
            tail = newNode;
        }

        size++;
        modCount++;
    }

    @Override
    public void addAfter(T element, T target) {
        if (element == null) {
            throw new IllegalArgumentException("Null elements are not allowed");
        }

        checkNotEmpty();

        DoublyNode<T> current = head;
        boolean found = false;

        while (current != null && !found) {
            T value = current.getValue();
            if ((value == null && target == null) || (value != null && value.equals(target))) {
                found = true;
            } else {
                current = current.getNext();
            }
        }

        if (!found) {
            throw new ElementNotFoundException("Target not found: " + target);
        }

        DoublyNode<T> newNode = new DoublyNode<>(element);
        DoublyNode<T> next = current.getNext();

        // -- link current - newNode - next
        current.setNext(newNode);
        newNode.setPrev(current);
        newNode.setNext(next);

        if (next != null) {
            next.setPrev(newNode);
        } else {
            tail = newNode;
        }

        size++;
        modCount++;
    }

    // ---------------- methods from ListADT
    @Override
    public T removeFirst() {
        checkNotEmpty();

        T result = head.getValue();
        head = head.getNext();

        if (head == null) {
            tail = null;
        } else {
            head.setPrev(null);
        }

        size--;
        modCount++;
        return result;
    }

    @Override
    public T removeLast() {
        checkNotEmpty();

        T result = tail.getValue();
        tail = tail.getPrev();

        if (tail == null) {
            head = null;
        } else {
            tail.setNext(null);
        }

        size--;
        modCount++;
        return result;
    }

    @Override
    public T remove(T element) {
        if (element == null) {
            throw new IllegalArgumentException("Null elements are not allowed");
        }

        checkNotEmpty();

        DoublyNode<T> current = head;

        while (current != null) {
            T value = current.getValue();

            if ((value == null && element == null) || (value != null && value.equals(element))) {
                if (current == head) {
                    return removeFirst();
                } else if (current == tail) {
                    return removeLast();
                } else {
                    DoublyNode<T> prev = current.getPrev();
                    DoublyNode<T> next = current.getNext();

                    prev.setNext(next);
                    next.setPrev(prev);

                    size--;
                    modCount++;
                    return value;
                }
            }
            current = current.getNext();
        }
        throw new ElementNotFoundException("Element Not found: " + element);
    }

    @Override
    public T first() {
        checkNotEmpty();
        return head.getValue();
    }

    @Override
    public T last() {
        checkNotEmpty();
        return tail.getValue();
    }

    @Override
    public boolean contains(T target) {
        DoublyNode<T> current = head;

        while (current != tail) {
            T value = current.getValue();
            if ((value == null && target == null) || (value != null && value.equals(target))) {
                return true;
            }
            current = current.getNext();
        }
        return false;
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
        return new DLUIterator();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");

        DoublyNode<T> current = head;
        while (current != null) {
            sb.append(current.getValue());
            if (current.getNext() != null) {
                sb.append(", ");
            }
            current = current.getNext();
        }

        return sb.append("]").toString();
    }

    //---------------- HELPER
    private void checkNotEmpty() {
        if (size == 0) {
            throw new EmptyCollectionException("List is empty");
        }
    }

    private class DLUIterator implements Iterator<T> {

        private DoublyNode<T> current;
        private DoublyNode<T> lastReturned;
        private int expectedModCount;
        private boolean okToRemove;

        public DLUIterator() {
            this.current = head;
            this.lastReturned = null;
            this.expectedModCount = modCount;
            this.okToRemove = false;
        }

        private void checkModCount() {
            if (expectedModCount != modCount) {
                throw new ConcurrentModificationException("Collection was modified while iterating");
            }
        }

        @Override
        public boolean hasNext() {
            checkModCount();
            return current != null;
        }

        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoNextElementException("No more elements");
            }

            lastReturned = current;
            T value = current.getValue();
            current = current.getNext();

            okToRemove = true;
            return value;
        }

        @Override
        public void remove() {
            checkModCount();

            if (!okToRemove || lastReturned == null) {
                throw new IllegalStateException("Remove without a valid next");
            }

            T valueToRemove = lastReturned.getValue();

            DoubleLinkedUnorderedList.this.remove(valueToRemove);

            expectedModCount++;
            okToRemove = false;
            lastReturned = null;
        }
    }
}
