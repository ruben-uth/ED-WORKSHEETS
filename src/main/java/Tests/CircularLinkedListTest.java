package Tests;

import Exceptions.EmptyCollectionException;
import Exceptions.ElementNotFoundException;
import Exceptions.NoNextElementException;

import Linked.CircularLinkedList;

import java.util.Iterator;

/**
 *
 * @author ruben
 */
public class CircularLinkedListTest {

    public static void main(String[] args) {
        CircularLinkedList<Integer> list = new CircularLinkedList<>();

        System.out.println("Is it empty? " + list.isEmpty());
        System.out.println("Size: " + list.size());
        System.out.println();

        // ------------------- ADD TO FRONT - REAR
        list.addToFront(20);
        list.addToRear(16);
        list.addToRear(27);
        list.addToRear(92);

        System.out.println("List -> " + list);
        System.out.println("Size: " + list.size());
        System.out.println("First -> " + list.first());
        System.out.println("Last -> " + list.last());
        System.out.println();

        // ------------------- ITERATOR
        System.out.println("Iterator elements: ");
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            System.out.println(it.next());
        }
        System.out.println();

        // ----------------- CONTAINS
        System.out.println("Contains 27? " + list.contains(27));
        System.out.println("Contains 100? " + list.contains(100));
        System.out.println();

        // ---------------- REMOVALS
        try {
            System.out.println("Remove first -> " + list.removeFirst());
            System.out.println("List -> " + list);
            System.out.println("Size: " + list.size());
            System.out.println();

            System.out.println("Remove last -> " + list.removeLast());
            System.out.println("List -> " + list);
            System.out.println("Size: " + list.size());
            System.out.println();

            System.out.println("Remove element 16 -> " + list.remove(16));
            System.out.println("List -> " + list);
            System.out.println("Size: " + list.size());
            System.out.println();

        } catch (EmptyCollectionException | ElementNotFoundException e) {
            System.out.println("Unexcepected exception/s: " + e.getMessage());
        }

        // ------------------ TESTING EXCEPTIONS
        System.out.println("Clearing the list...");
        try {
            while (!list.isEmpty()) {
                System.out.println("Removed -> " + list.removeFirst());
            }

            System.out.println("List (now - empty) -> " + list);
            System.out.println("Calling remove first again");
            list.removeFirst();

        } catch (EmptyCollectionException e) {
            System.out.println("Excepected: " + e.getMessage());
        }

        System.out.println();
        System.out.println("Testing now the iterator in te empty list...");
        Iterator<Integer> it2 = list.iterator();
        System.out.println("has next? " + it2.hasNext());
        System.out.println("calling next method in the empty iterator...");
        try {
            it2.next();
        } catch (NoNextElementException e) {
            System.out.println("Excepected: " + e.getMessage());
        }

    }

}
