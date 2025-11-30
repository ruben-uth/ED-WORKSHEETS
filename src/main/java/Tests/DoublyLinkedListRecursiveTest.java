package Tests;

import Linked.DoublyLinkedList;

/**
 *
 * @author ruben
 */
// ------------------ FICHA 7 - EX 2 - RECURSIVE METHODS
public class DoublyLinkedListRecursiveTest {

    public static void main(String[] args) {
        DoublyLinkedList<Integer> list = new DoublyLinkedList<>();

        list.insertAtHead(20);
        list.insertAtHead(16);
        list.insertAtHead(27);
        list.insertAtHead(92);

        System.out.println("Forward - recursive: ");
        list.printForwardRecursive();

        System.out.println("Backward - recursive: ");
        list.printBackwardRecursive();
    }

}
