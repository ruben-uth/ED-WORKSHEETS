package Tests;

import Classes.ArrayUnorderedList;

import Exceptions.ElementNotFoundException;
import Exceptions.EmptyCollectionException;
import Exceptions.NoNextElementException;

import java.util.Iterator;

/**
 *
 * @author ruben
 */
public class ArrayUnorderedListTest {

    public static void main(String[] args) {
        //--------- creting list

        ArrayUnorderedList<Integer> list = new ArrayUnorderedList<>(4);

        System.out.println("------------Initial tests------------");
        System.out.println("Empty list? " + list.isEmpty());
        System.out.println("Initial size: " + list.size());
        System.out.println();

        // ---------------- ADDING - FRONT - REAR
        list.addToFront(5);
        list.addToRear(10);
        list.addToFront(3);
        list.addToRear(20);

        System.out.println("List after the adding's -> " + list);
        System.out.println("Size: " + list.size());
        System.out.println("First -> " + list.first());
        System.out.println("Last -> " + list.last());
        System.out.println();

        // ---------------- ADDING - AFTER
        list.addAfter(7, 5);
        System.out.println("List after the adding AFTER -> " + list);
        System.out.println("Size: " + list.size());
        System.out.println();

        // ---------------- ITERATOR
        Iterator<Integer> it = list.iterator();
        System.out.println("Element: ");
        while (it.hasNext()) {
            System.out.println(it.next() + " ");
        }
        System.out.println();

        // ---------------- CONTAINS
        System.out.println("contains 7? " + list.contains(7));
        System.out.println("contains 99? " + list.contains(99));
        System.out.println();

        // ---------------- REMOVE - FIRST - LAST - ELEMENT
        try {
            Integer first = list.removeFirst();
            System.out.println("Removed (first) -> " + first);
            System.out.println("List -> " + list);
            System.out.println("Size: " + list.size());
            System.out.println();

            Integer last = list.removeLast();
            System.out.println("Removed (last) -> " + last);
            System.out.println("List -> " + list);
            System.out.println("Size: " + list.size());
            System.out.println();

            Integer removed = list.remove(7);
            System.out.println("Removed (element 7) -> " + removed);
            System.out.println("List -> " + list);
            System.out.println("Size: " + list.size());
            System.out.println();

        } catch (EmptyCollectionException e) {
            System.out.println("EmptyCollectionException on removing: " + e.getMessage());
        } catch (ElementNotFoundException e) {
            System.out.println("ElementNotFoundException on removing: " + e.getMessage());
        }

        // ---------------- REMOVE - FIRST WITH NO ELEMENTS - TRYING THE EXCEPTION IF IS IT WORKING
        try {
            while (!list.isEmpty()) {
                list.removeFirst();
            }

            System.out.println("List now -> " + list + " (empty)");
            System.out.println("Calling remove first again (knowing it's empty tho)");
            list.removeFirst();
        } catch (EmptyCollectionException e) {
            System.out.println("Excepected: EmptyCollectionException: " + e.getMessage());
        }

        // ---------------- ITERATOR NEXT WITH NO ELEMENTS - TRYING THE EXCEPTION IF IS IT WORKING
        System.out.println();

        try {
            Iterator<Integer> it2 = list.iterator();
            System.out.println("has next? " + it2.hasNext());
            System.out.println("Calling next in a empty iterator...");
            it2.next();
        } catch (NoNextElementException e) {
            System.out.println("Excepected: NoNextElementException: " + e.getMessage());
        }

        System.out.println();
    }

}
