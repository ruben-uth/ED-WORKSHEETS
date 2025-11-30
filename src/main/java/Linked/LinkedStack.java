package Linked;

import Interfaces.StackADT;
import Exceptions.EmptyStackException;
import Classes.LinearNode;

public class LinkedStack<T> implements StackADT<T> {

    private LinearNode<T> top;
    private int count;

    public LinkedStack() {
        this.top = null;
        this.count = 0;
    }

    @Override
    public void push(T element) {
        if (element == null) {
            throw new IllegalArgumentException("Elements cannot be null");
        }

        LinearNode<T> newNode = new LinearNode<T>(element);
        newNode.setNext(top);
        top = newNode;
        count++;
    }

    @Override
    public T pop() {
        if (isEmpty()) {
            throw new EmptyStackException("Stack is empty");
        }

        T result = top.getValue();
        top = top.getNext();
        count--;
        return result;
    }

    @Override
    public T peek() {
        if (isEmpty()) {
            throw new EmptyStackException("Stack is empty");
        }

        return top.getValue();
    }

    @Override
    public boolean isEmpty() {
        return top == null;
    }

    @Override
    public int size() {
        return count;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (LinearNode<T> n = top; n != null; n = n.getNext()) {
            sb.append(n.getValue());
            if (n.getNext() != null) {
                sb.append(", ");
            }
        }

        return sb.append("]").toString();
    }
}
