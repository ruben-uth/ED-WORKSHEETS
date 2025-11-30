package Classes;

/**
 *
 * @author ruben
 */
public class LinearNode<T> {
    private T value;
    private LinearNode<T> next;

    public LinearNode(T value) {
        this.value = value;
        this.next = null;
    }

    public T getValue() {
        return value;
    }

    public void setValue(T value) {
        this.value = value;
    }

    public LinearNode<T> getNext() {
        return next;
    }

    public void setNext(LinearNode<T> next) {
        this.next = next;
    }
}
