package Linked;

import Classes.DoublyNode;
import Exceptions.*;
import Interfaces.OrderedListADT;

import java.util.Iterator;
import java.util.ConcurrentModificationException;

/**
 *
 * @author ruben
 */
public class DoubleLinkedOrderedList<T extends Comparable<? super T>> implements OrderedListADT<T> {

    private DoublyNode<T> head;
    private DoublyNode<T> tail;
    private int size;
    private int modCount;

    public DoubleLinkedOrderedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
        this.modCount = 0;
    }

    @Override
    public void add(T element) {
        if (element == null) {
            throw new IllegalArgumentException("Error - the element provided is null");
        }

        DoublyNode<T> newNode = new DoublyNode<T>(element);

        if (size == 0) {
            head = tail = newNode;
            size = 1;
            return;
        }

        //beggining
        if (element.compareTo(head.getValue()) <= 0) {
            newNode.setNext(head);
            head.setPrev(newNode);
            head = newNode;
            size++;
            return;
        }

        //end
        if (element.compareTo(tail.getValue()) >= 0) {
            tail.setNext(newNode);
            newNode.setPrev(tail);
            tail = newNode;
            size++;
            return;
        }

        //middle
        DoublyNode<T> current = head.getNext();
        while (current != null && current.getValue().compareTo(element) <= 0) {
            current = current.getNext();
        }

        DoublyNode<T> prev = current.getPrev();

        newNode.setPrev(prev);
        newNode.setNext(current);
        prev.setNext(newNode);
        current.setPrev(newNode);

        size++;
        modCount++;
    }

    @Override
    public T removeFirst() {
        checkNotEmpty();
        T value = head.getValue();

        if (size == 1) {
            head = tail = null;
        } else {
            head = head.getNext();
            head.setPrev(null);
        }
        size--;
        modCount++;
        return value;
    }

    @Override
    public T removeLast() {
        checkNotEmpty();
        T value = tail.getValue();

        if (size == 1) {
            head = tail = null;
        } else {
            tail = tail.getPrev();
            tail.setNext(null);
        }
        size--;
        modCount++;
        return value;
    }

    @Override
    public T remove(T element) {
        if (element == null) {
            throw new IllegalArgumentException("Null element");
        }
        checkNotEmpty();

        DoublyNode<T> current = head;
        while (current != null && !current.getValue().equals(element)) {
            current = current.getNext();
        }

        if (current == null) {
            throw new ElementNotFoundException("Element not found: " + element);
        }

        T value = current.getValue();

        if (current == head) {
            return removeFirst();
        }

        if (current == tail) {
            return removeLast();
        }

        DoublyNode<T> prev = current.getPrev();
        DoublyNode<T> next = current.getNext();
        prev.setNext(next);
        next.setPrev(prev);

        size--;
        modCount++;
        return value;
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
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean contains(T target) {
        if (target == null) {
            return false;
        }

        DoublyNode<T> current = head;
        while (current != null) {
            if (current.getValue().equals(target)) {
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
        return new DLLIterator();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        DoublyNode<T> curs = head;
        while (curs != null) {
            sb.append(curs.getValue());
            curs = curs.getNext();
            if (curs != null) {
                sb.append(", ");
            }
        }
        return sb.append("]").toString();
    }

    public void checkNotEmpty() {
        if (size == 0) {
            throw new EmptyCollectionException("List is empty.");
        }
    }

    private class DLLIterator implements Iterator<T> {

        private DoublyNode<T> current;
        private DoublyNode<T> lastReturned;
        private int expectedModCount;
        private boolean okToRemove;

        public DLLIterator() {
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

            DoubleLinkedOrderedList.this.remove(valueToRemove);

            expectedModCount++;
            okToRemove = false;
            lastReturned = null;
        }
    }
}
