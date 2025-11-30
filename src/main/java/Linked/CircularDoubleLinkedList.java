package Linked;

import Classes.DoublyNode;

import Exceptions.EmptyCollectionException;
import Exceptions.ElementNotFoundException;
import Exceptions.NoNextElementException;

import Interfaces.ListADT;
import java.util.ConcurrentModificationException;

import java.util.Iterator;

/**
 *
 * @author ruben
 */
// ----------------- FICHA 6 - EX 5
public class CircularDoubleLinkedList<T> implements ListADT<T> {

    private DoublyNode<T> tail;
    private int size;
    private int modCount;

    public CircularDoubleLinkedList() {
        this.tail = null;
        this.size = 0;
        this.modCount = 0;
    }

    // --------------- ListADT metods
    @Override
    public T removeFirst() {
        checkNotEmpty();

        DoublyNode<T> head = getHead();
        T result = head.getValue();

        if (size == 1) {
            tail = null;
        } else {
            DoublyNode<T> newHead = head.getNext();
            // this phase will make the difference because tail and head will join each other as next and prev
            tail.setNext(newHead);
            newHead.setPrev(tail);
        }
        size--;
        modCount++;
        return result;
    }

    @Override
    public T removeLast() {
        checkNotEmpty();

        DoublyNode<T> head = getHead();
        T result = tail.getValue();

        if (size == 1) {
            tail = null;
        } else {
            DoublyNode<T> newTail = tail.getPrev();
            // head is the same
            newTail.setNext(head);
            head.setPrev(newTail);
            tail = newTail;
        }
        size--;
        modCount++;
        return result;
    }

    @Override
    public T remove(T element) {
        checkNotEmpty();

        DoublyNode<T> head = getHead();
        DoublyNode<T> current = head;

        boolean found = false;
        int visited = 0;

        while (visited < size && !found) {
            T value = current.getValue();
            if ((value == null && element == null) || (value != null && value.equals(element))) {
                found = true;

            } else {
                current = current.getNext();
                visited++;
            }
        }

        if (!found) {
            throw new ElementNotFoundException("Element not found: " + element);
        }

        if (size == 1) {
            tail = null;
        } else if (current == getHead()) {
            return removeFirst();
        } else if (current == tail) {
            return removeLast();
        } else {
            DoublyNode<T> prev = current.getPrev();
            DoublyNode<T> next = current.getNext();

            prev.setNext(next);
            next.setPrev(prev);

            size--;
        }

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

        DoublyNode<T> current = getHead();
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
        return new CircularDoubleLinkedListIterator();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");

        if (!isEmpty()) {
            DoublyNode<T> current = getHead();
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

    //--------------------- EXTRAS
    public void addToFront(T element) {
        DoublyNode<T> newNode = new DoublyNode<T>(element);

        if (isEmpty()) {
            tail = newNode;
            tail.setNext(tail);
            tail.setPrev(tail);

        } else {
            DoublyNode<T> head = getHead();
            newNode.setNext(head);
            newNode.setPrev(tail);
            head.setPrev(newNode);
            tail.setNext(newNode);
        }

        modCount++;
        size++;
    }

    public void addToRear(T element) {
        DoublyNode<T> newNode = new DoublyNode<T>(element);

        if (isEmpty()) {
            tail = newNode;
            tail.setNext(tail);
            tail.setPrev(tail);

        } else {
            DoublyNode<T> head = getHead();
            newNode.setNext(head);
            newNode.setPrev(tail);
            head.setPrev(newNode);
            tail.setNext(newNode);
            tail = newNode;
        }

        modCount++;
        size++;
    }

    // --------------- HELPERS
    private void checkNotEmpty() {
        if (isEmpty()) {
            throw new EmptyCollectionException("List is empty");
        }
    }

    private DoublyNode<T> getHead() {
        if (tail == null) {
            return null;
        }

        return tail.getNext();
    }

    //------------------------------------------------------------------------------
    private class CircularDoubleLinkedListIterator implements Iterator<T> {

        private DoublyNode<T> current;
        private DoublyNode<T> lastReturned;
        private int visited;
        private int expectedModCount;
        private boolean okToRemove;

        public CircularDoubleLinkedListIterator() {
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
            checkModCount();

            if (!okToRemove || lastReturned == null) {
                throw new IllegalStateException("remove with invalid next");
            }

            T valueToRemove = lastReturned.getValue();

            CircularDoubleLinkedList.this.remove(valueToRemove);

            expectedModCount++;
            okToRemove = false;
            lastReturned = null;
        }
    }
}
