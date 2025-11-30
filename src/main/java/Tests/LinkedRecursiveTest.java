package Tests;

import Linked.Linked;

/**
 *
 * @author ruben
 */
// ---------------------- FICHA 7 - EXERCICIO 1 - RECURSIVIDADE
public class LinkedRecursiveTest {

    public static void main(String[] args) {
        Linked<Integer> list = new Linked<>();

        list.add(92);
        list.add(27);
        list.add(16);
        list.add(20);

        System.out.println("List (normal method)-> ");
        list.printList();

        System.out.println("List (recursive method) -> ");
        list.printRecursive();
    }

}
