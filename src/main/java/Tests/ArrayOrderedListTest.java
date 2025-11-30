package Tests;

import Classes.ArrayOrderedList;
import java.util.Iterator;

/**
 *
 * @author ruben
 */
public class ArrayOrderedListTest {

    public static void main(String[] args) {
        ArrayOrderedList<Integer> list = new ArrayOrderedList<>(4);

        list.add(5);
        list.add(2);
        list.add(9);
        list.add(1);
        list.add(7);

        System.out.println("List (Ordered): " + list);
        System.out.println("FIRST -> " + list.first());
        System.out.println("LAST -> " + list.last());
        System.out.println("Size: " + list.size());

        System.out.println("Iterator: ");
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            System.out.println(it.next() + " ");
        }

        System.out.println();

        System.out.println("REMOVE FIRST -> " + list.removeFirst());
        System.out.println("REMOVE LAST -> " + list.removeLast());
        System.out.println("remove(5) -> " + list.remove(5));
        System.out.println("After: " + list);
        System.out.println("Is the list empty? ANSWER -> " + list.isEmpty());

    }

}
