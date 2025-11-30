package Classes;

import Interfaces.StackADT;
import Exceptions.EmptyStackException;

public class ArrayStack<T> implements StackADT<T> {
    private static final int CAPACITY = 15;
    private T[] stack;
    private int top;

    public ArrayStack() {
        this.top = 0;
        this.stack = (T[]) new Object[CAPACITY];
    }

    public ArrayStack(int initialCapacity) {
        this.top = 0;
        this.stack = (T[]) new Object[initialCapacity];
    }

    private void expandCapacity() {
        T[] temp = (T[]) new Object[this.stack.length * 2];
        for (int i = 0; i < this.stack.length; i++) {
            temp[i] = this.stack[i];
        }
        this.stack = temp;
    }

    public int size() {
        return this.top;
    }

    @Override
    public void push(T element) {
        if (size() == this.stack.length) expandCapacity();
        this.stack[this.top++] = element;
    }

    @Override
    public boolean isEmpty() {
        return this.top == 0;
    }

    @Override
    public T pop(){
        if (isEmpty()) throw new EmptyStackException("Stack is empty");
        top--;
        T result = this.stack[top];
        this.stack[top] = null;
        return result;
    }

    @Override
    public T peek() {
        if (isEmpty()) throw new EmptyStackException("Stack is empty");
        return this.stack[top - 1];
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < this.top; i++) {
            sb.append(this.stack[i]);
            if (i != this.top - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}
