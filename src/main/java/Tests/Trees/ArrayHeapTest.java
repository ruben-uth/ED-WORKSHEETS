package Tests.Trees;

import Classes.Trees.ArrayHeap;

/**
 *
 * @author ruben
 */
public class ArrayHeapTest {

    public static void main(String[] args) {
        ArrayHeap<Integer> heap = new ArrayHeap<Integer>();

        int[] values = {20, 7, 15, 22, 9, 3, 12};

        System.out.println("Inserting values in the heap");
        for (int i = 0; i < values.length; i++) {
            int v = values[i];
            System.out.println("    addElement(" + v + ")");
            heap.addElement(v);
            System.out.println("    heap (inOrder) -> " + heap.toString());
        }

        System.out.println("\nMinimum element (atm): " + heap.findMin());

        System.out.println("\nAlways removing the minimum element atm: ");
        while (!heap.isEmpty()) {
            int min = heap.removeMin();
            System.out.println("    remove min: " + min + "   heap(in order) -> " + heap.toString());
        }

        System.out.println("\nEmpty heap - size: " + heap.size() + ", is empty? " + heap.isEmpty());
    }

}
