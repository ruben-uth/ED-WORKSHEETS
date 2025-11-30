package Tests.Trees;

import Linked.Trees.LinkedHeap;

/**
 *
 * @author ruben
 */
public class LinkedHeapTest {

    public static void main(String[] args) {

        LinkedHeap<Integer> heap = new LinkedHeap<>();

        int[] values = {20, 7, 15, 22, 9, 3, 12};

        System.out.println("Inserting values in the linked heap:");
        for (int v : values) {
            System.out.println("    addElement(" + v + ")");
            heap.addElement(v);
            System.out.println("    (min atm) -> " + heap.findMin());
        }

        System.out.println("\nMinimum element (atm): " + heap.findMin());

        System.out.println("\nAlways removing the minimum element atm:");
        while (!heap.isEmpty()) {
            Integer min = heap.removeMin();
            System.out.println("    removeMin: " + min);
        }

        System.out.println("\nEmpty heap? " + heap.isEmpty());
    }

}
