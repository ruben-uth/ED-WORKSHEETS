package Classes;

import Interfaces.SmackStackADT;
import Exceptions.EmptyStackException;

/**
 *
 * @author ruben
 */
public class SmackStack<T> extends ArrayStack<T> implements SmackStackADT<T> {

    public SmackStack() {
        super();
    }

    public SmackStack(int initialCapacity) {
        super(initialCapacity);
    }

    @Override
    public T smack() {
        if (isEmpty()) {
            throw new EmptyStackException("Stack is empty");
        }

        ArrayStack<T> temp = new ArrayStack<>(this.size());

        while (this.size() > 1) {
            temp.push(this.pop());
        }

        T bottom = this.pop();

        while (!temp.isEmpty()) {
            this.push(temp.pop());
        }

        return bottom;
    }
}
