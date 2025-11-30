package Linked;

import Classes.DoublyNode;

/**
 *
 * @author ruben
 */
public class DoublyLinkedList<T> {

    private DoublyNode<T> head;
    private DoublyNode<T> tail;
    private int size;

    public DoublyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public void insertAtHead(T value) {
        DoublyNode<T> newNode = new DoublyNode<>(value);

        if (isEmpty()) {
            head = tail = newNode;
            //falta atualizar o prev e next do newNode
        } else {
            newNode.setNext(head);
            head.setPrev(newNode);
            head = newNode;
        }
        size++;
    }

    public T removeFirst() {
        if (isEmpty()) {
            throw new IllegalStateException("Lista vazia.");
        }

        T value = head.getValue();
        head = head.getNext();

        if (head == null) {
            tail = null;
        } else {
            head.setPrev(null);
        }

        size--;
        return value;
    }

    public T removeLast() {
        if (isEmpty()) {
            throw new IllegalStateException("Lista vazia.");
        }

        T value = tail.getValue();
        tail = tail.getPrev();

        if (tail == null) {
            head = null;
        } else {
            tail.setNext(null);
        }

        size--;
        return value;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void printList() {
        if (isEmpty()) {
            System.out.println("Lista vazia.");
            return;
        }

        DoublyNode<T> current = head;
        while (current != null) {
            System.out.print(current.getValue() + " - ");
            current = current.getNext();
        }
        System.out.println("null");
    }

    // ------------------ FICHA 7 - EX 2 - RECURSIVE METHODS
    // ---- Forward
    public void printForwardRecursive() {
        printForwardRecursive(this.head);
        System.out.println();
    }

    private void printForwardRecursive(DoublyNode<T> node) {
        if (node == null) {
            return;
        }

        System.out.println(node.getValue() + " ");
        printForwardRecursive(node.getNext());
    }

    // ---- Backward
    public void printBackwardRecursive() {
        printBackwardRecursive(this.tail);
        System.out.println();
    }

    private void printBackwardRecursive(DoublyNode<T> node) {
        if (node == null) {
            return;
        }

        System.out.println(node.getValue() + " ");
        printBackwardRecursive(node.getPrev());
    }
}
