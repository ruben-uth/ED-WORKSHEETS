package Classes.Trees;

import Exceptions.EmptyCollectionException;

import Interfaces.HeapADT;

/**
 *
 * @author ruben
 */
public class ArrayHeap<T> extends ArrayBinaryTree<T> implements HeapADT<T> {

    private static final int DEFUALT_CAPACITY = 50;
    private static final int FACTOR = 2;

    public ArrayHeap() {
        super();
    }

    public ArrayHeap(T element) {
        super(element);
    }

    /**
     * Adds the specified element to this heap in the appropriate position
     * according to its key value. Note that equal elements are added to the
     * right.
     *
     * @param obj the element to be added to this heap
     */
    @Override
    public void addElement(T obj) {
        if (count == tree.length) {
            expandCapacity();
        }

        tree[count] = obj; //adds in the last position
        count++;

        if (count > 1) {
            heapifyAdd();
        }
    }

    /**
     * Expands the capacity of the array used by the heap.
     */
    protected void expandCapacity() {
        T[] larger = (T[]) (new Object[tree.length * FACTOR]);

        for (int i = 0; i < tree.length; i++) {
            larger[i] = tree[i];
        }

        tree = larger;
    }

    /**
     * Reorders this heap to maintain the ordering property after adding a node.
     */
    private void heapifyAdd() {
        T temp;
        int next = count - 1;
        temp = tree[next];
        while ((next != 0) && (((Comparable) temp).compareTo(tree[(next - 1) / 2]) < 0)) {
            tree[next] = tree[(next - 1) / 2];
            next = (next - 1) / 2;
        }
        tree[next] = temp;
    }

    @Override
    public T removeMin() {
        if (isEmpty()) {
            throw new EmptyCollectionException("Heap");
        }

        T min = tree[0];

        tree[0] = tree[count - 1];
        tree[count - 1] = null;
        count--;

        if (count > 0) {
            heapifyRemove();
        }

        return min;
    }

    /**
     * Reorders this heap to maintain the ordening property after removing the
     * root
     */
    private void heapifyRemove() {
        T temp;
        int node = 0;
        int left = 1;
        int right = 2;
        int next;

        if ((tree[left] == null) && (tree[right] == null)) {
            next = count;
        } else if (tree[left] == null) {
            next = right;
        } else if (tree[right] == null) {
            next = left;
        } else if (((Comparable) tree[left]).compareTo(tree[right]) < 0) {
            next = left;
        } else {
            next = right;
        }

        temp = tree[node];

        while ((next < count) && (((Comparable) tree[next]).compareTo(temp) < 0)) {
            tree[node] = tree[next];
            node = next;
            left = 2 * node + 1;
            right = 2 * (node + 1);

            if ((tree[left] == null) && (tree[right] == null)) {
                next = count;
            } else if (tree[left] == null) {
                next = right;
            } else if (tree[right] == null) {
                next = left;
            } else if (((Comparable) tree[left]).compareTo(tree[right]) < 0) {
                next = left;
            } else {
                next = right;
            }
        }
        tree[node] = temp;
    }

    @Override
    public T findMin() {
        if (isEmpty()) {
            throw new EmptyCollectionException("Heap");
        }

        return tree[0];
    }

}
