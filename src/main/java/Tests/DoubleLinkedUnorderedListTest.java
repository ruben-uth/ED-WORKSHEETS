package Tests;

import Linked.DoubleLinkedUnorderedList;
import Exceptions.EmptyCollectionException;
import Exceptions.ElementNotFoundException;
import Exceptions.NoNextElementException;
import java.util.Iterator;

/**
 *
 * @author ruben
 */
public class DoubleLinkedUnorderedListTest {

    public static void main(String[] args) {
        DoubleLinkedUnorderedList<Integer> list = new DoubleLinkedUnorderedList<>();

        System.out.println("Is it Empty? " + list.isEmpty());
        System.out.println("Initial size: " + list.size());
        System.out.println();

        // ------------------ ADD TO FRONT - REAR
        list.addToFront(5);
        list.addToRear(10);
        list.addToFront(3);
        list.addToRear(20);

        System.out.println("List after the ADDING'S -> " + list);
        System.out.println("Size: " + list.size());
        System.out.println("First -> " + list.first());
        System.out.println("Last -> " + list.last());
        System.out.println();

        // ------------------ ADD AFTER
        list.addAfter(7, 5);
        System.out.println("List after the adding AFTER -> " + list);
        System.out.println("Size: " + list.size());
        System.out.println();

        // ------------------ ITERATOR
        System.out.println("Element -> ");
        Iterator<Integer> it = list.iterator();

        while (it.hasNext()) {
            System.out.println(it.next() + " ");
        }

        System.out.println();

        // ------------------ CONTAINS
        System.out.println("Contains 7? " + list.contains(7));
        System.out.println("Contains 99? " + list.contains(99));
        System.out.println();

        // ------------------ REMOVALS
        try {
            System.out.println("Removeed (first) -> " + list.removeFirst());
            System.out.println("List -> " + list);
            System.out.println("Size: " + list.size());
            System.out.println();

            System.out.println("Removeed (last) -> " + list.removeLast());
            System.out.println("List -> " + list);
            System.out.println("Size: " + list.size());
            System.out.println();

            System.out.println("Removed (element) -> " + list.remove(7));
            System.out.println("List -> " + list);
            System.out.println("Size: " + list.size());
            System.out.println();

        } catch (EmptyCollectionException | ElementNotFoundException e) {
            System.out.println("Unexcepecter exception/s: " + e.getMessage());
        }

        // ------------------ TEST - EmptyCollectionException
        System.out.println("List before clear -> " + list);
        try {
            while (!list.isEmpty()) {
                list.removeFirst();
            }
            System.out.println("list now (empty) -> " + list);
            System.out.println("Calling remove first again (knowing it's empty tho)");
            list.removeFirst();

        } catch (EmptyCollectionException e) {
            System.out.println("Excepected: " + e.getMessage());
        }

        // ------------------ TEST - NoNextElementException
        System.out.println();
        System.out.println("Has next? " + list.iterator().hasNext());
        System.out.println("Into a empty iterator: ");
        try {
            Iterator<Integer> it2 = list.iterator();
            it2.next();
        } catch (NoNextElementException e) {
            System.out.println("Excepected: " + e.getMessage());
        }

    }

}
