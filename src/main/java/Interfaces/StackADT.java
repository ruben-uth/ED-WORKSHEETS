package Interfaces;

public interface StackADT<T> {
    public void push(T element);
    public boolean isEmpty();
    public T pop();
    public T peek();
    public int size();
    @Override
    public String toString();
}
