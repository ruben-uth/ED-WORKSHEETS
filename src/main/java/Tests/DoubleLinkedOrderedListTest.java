package Tests;

import Linked.DoubleLinkedOrderedList;

/**
 *
 * @author ruben
 */
public class DoubleLinkedOrderedListTest {
    public static void main(String[] args) {
        DoubleLinkedOrderedList<Integer> list = new DoubleLinkedOrderedList<>();
        list.add(5);
        list.add(2);
        list.add(9);
        list.add(1);
        list.add(7);
        list.add(5);
        
        System.out.println("Ordered list -> " + list);
        System.out.println("First: " + list.first());
        System.out.println("Last: " + list.last());
        System.out.println("Size - " + list.size());
        
        System.out.println("Remove First -> " + list.removeFirst());
        System.out.println("Remove Last -> " + list.removeLast());
        System.out.println("Remove(5) -> " + list.remove(5));
        System.out.println("After -> " + list);
    }
    
}
