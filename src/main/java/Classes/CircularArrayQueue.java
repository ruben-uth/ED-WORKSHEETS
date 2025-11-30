package Classes;

import Interfaces.QueueADT;
import Exceptions.EmptyQueueException;

/**
 *
 * @author ruben
 */
public class CircularArrayQueue<T> implements QueueADT<T> {

    private static final int DEFAULT_SIZE = 10;
    private static final int FACTOR = 2;

    private T[] elements;
    private int front;
    private int rear;
    private int count;

    public CircularArrayQueue() {
        this(DEFAULT_SIZE);
    }

    public CircularArrayQueue(int initialCapacity) {
        if (initialCapacity <= 0) {
            throw new IllegalArgumentException("Initial capacity cannot be null");
        }

        this.elements = (T[]) new Object[initialCapacity];
        this.front = 0;
        this.rear = elements.length - 1;
        this.count = 0;
    }

    @Override
    public void enqueue(T element) {
        if (element == null) {
            throw new IllegalArgumentException("Element cannot be null");
        }

        if (count == elements.length) {
            expandCapacity();
        }

        rear = (rear + 1) % elements.length;
        elements[rear] = element;
        count++;
    }

    @Override
    public T dequeue() {
        if (isEmpty()) {
            throw new EmptyQueueException("Queue is already empty");
        }
        T result = elements[front];
        elements[front] = null;
        front = (front + 1) % elements.length;
        count--;
        return result;
    }

    @Override
    public T first() {
        if (isEmpty()) {
            throw new EmptyQueueException("Queue is empty");
        }

        return elements[front];
    }

    @Override
    public boolean isEmpty() {
        return count == 0;
    }

    @Override
    public int size() {
        return count;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < count; i++) {
            int index = (front + i) % elements.length;
            sb.append(elements[index]);
            if (i < count - 1) {
                sb.append(", ");
            }
        }
        return sb.append("]").toString();
    }

    private void expandCapacity() {
        int newCapacity = elements.length * FACTOR;

        T[] newArray = (T[]) new Object[newCapacity];

        for (int i = 0; i < count; i++) {
            newArray[i] = elements[(front + i) % elements.length];
        }

        elements = newArray;
        front = 0;
        rear = count - 1;
    }
}
