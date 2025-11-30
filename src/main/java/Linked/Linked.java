package Linked;

import Classes.LinearNode;

/**
 * Lista ligada simples genérica. - add(T): insere no INÍCIO da lista -
 * remove(T): remove a primeira ocorrência e DEVOLVE o valor removido -
 * printList(): imprime elementos na ordem atual
 */
public class Linked<T> {

    private LinearNode<T> head;
    private int size;

    public Linked() {
        this.head = null;
        this.size = 0;
    }

    /**
     * Adiciona no início da lista.
     *
     * @throws IllegalArgumentException se value for null
     */
    public void add(T value) {
        if (value == null) {
            throw new IllegalArgumentException("Valor nulo não é permitido.");
        }
        LinearNode<T> newNode = new LinearNode<>(value);
        newNode.setNext(head);   // inserir no início
        head = newNode;
        size++;
    }

    /**
     * Remove a primeira ocorrência de 'value' e DEVOLVE o valor removido.
     *
     * @throws IllegalStateException se a lista estiver vazia
     * @throws IllegalArgumentException se o valor não existir na lista
     * @throws IllegalArgumentException se value for null
     */
    public T remove(T value) {
        if (value == null) {
            throw new IllegalArgumentException("Valor nulo não é permitido.");
        }
        if (head == null) {
            throw new IllegalStateException("Lista vazia. Não é possível remover.");
        }

        // Caso especial: remover a cabeça
        if (head.getValue().equals(value)) {
            T removed = head.getValue();
            head = head.getNext();
            size--;
            return removed;
        }

        // Procurar mantendo referência ao nó anterior
        LinearNode<T> prev = head;
        LinearNode<T> current = head.getNext();

        while (current != null && !current.getValue().equals(value)) {
            prev = current;
            current = current.getNext();
        }

        if (current == null) {
            throw new IllegalArgumentException("Valor não encontrado na lista.");
        }

        // 'prev' é o anterior ao nó a remover
        prev.setNext(current.getNext());
        size--;
        return current.getValue();
    }

    public void printList() {
        LinearNode<T> current = head;
        while (current != null) {
            System.out.println(current.getValue() + " - ");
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

    // --------------------- FICHA 7 - EXERCICIO 1 - RECURSIVIDADE
    public void printRecursive() {
        printRecursive(this.head);
    }

    private void printRecursive(LinearNode<T> node) {
        if (node == null) {
            System.out.println();
            return;
        }

        System.out.println(node.getValue() + " ");
        printRecursive(node.getNext());
    }

    // --------------------- FICHA 8 - for ex 2
    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", size: " + size);
        }

        LinearNode<T> current = head;
        int i = 0;

        while (i < index) {
            current = current.getNext();
            i++;
        }

        return current.getValue();
    }
}
