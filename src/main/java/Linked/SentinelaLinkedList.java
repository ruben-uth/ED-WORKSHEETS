package Linked;
import Classes.LinearNode;

/**
 *
 * @author ruben
 */
public class SentinelaLinkedList<T> {
    private LinearNode<T> head;  //
    private int size;

    public SentinelaLinkedList() {
        head = new LinearNode<>(null);
        size = 0;
    }
    //faça um add first e add last
    public void add(T value) {
        LinearNode<T> newNode = new LinearNode<>(value);

        LinearNode<T> current = head;
        while (current.getNext() != null) {
            current = current.getNext();
        }

        current.setNext(newNode);
        size++;
    }

    public boolean remove(T value) {
        if (size == 0) {
            throw new IllegalStateException("Lista vazia. Não é possível remover.");
        }

        LinearNode<T> current = head;//este deveria ser o previous
        //o current deveria ser o head.getNext()
        while (current.getNext() != null && !current.getNext().getValue().equals(value)) {
            current = current.getNext();
        }

        if (current.getNext() == null) {
            throw new IllegalArgumentException("Valor não encontrado na lista.");
        } else {
            //ver comentário no ex1
            current.setNext(current.getNext().getNext());
            size--;
            return true;
        }
    }
    //ver comentário no ex1
    public void printList() {
        if (size == 0) {
            System.out.println("Lista vazia.");
            return;
        }

        LinearNode<T> current = head.getNext();
        while (current != null) {
            System.out.print(current.getValue() + " - ");
            current = current.getNext();
        }
        System.out.println("null");
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}

