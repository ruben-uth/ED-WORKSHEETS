package Classes.Trees;

import Interfaces.BinarySearchTreeADT;

import Exceptions.ElementNotFoundException;

/**
 *
 * @author ruben
 */
public class ArrayBinarySearchTree<T> extends ArrayBinaryTree<T> implements BinarySearchTreeADT<T> {
    
    private final int FACTOR = 2;

    protected int height;
    protected int maxIndex;

    /**
     * Creates an empty binary search tree
     */
    public ArrayBinarySearchTree() {
        super();
        height = 0;
        maxIndex = -1;
    }

    /**
     * Creates a binary search tree with the specified element as its root
     *
     * @param element the element that will become the root of the new tree
     */
    public ArrayBinarySearchTree(T element) {
        super(element);
        height = 0;
        maxIndex = -1;
    }

    @Override
    public void addElement(T element) {
        // guarantee enough space
        if (tree.length < maxIndex * 2 + 3) {
            expandCapacity();
        }

        Comparable<T> tempElement = (Comparable<T>) element;

        if (isEmpty()) {
            tree[0] = element;
            maxIndex = 0;
        } else {
            boolean added = false;
            int currentIndex = 0;

            while (!added) {
                if (tempElement.compareTo(tree[currentIndex]) < 0) {
                    // goes to the left
                    int left = currentIndex * 2 + 1;

                    if (tree[left] == null) {
                        tree[left] = element;
                        added = true;
                        if (left > maxIndex) {
                            maxIndex = left;
                        }
                    } else {
                        currentIndex = left;
                    }
                } else {
                    //goes to the right
                    int right = currentIndex * 2 + 2;

                    if (tree[right] == null) {
                        tree[right] = element;
                        added = true;
                        if (right > maxIndex) {
                            maxIndex = right;
                        }
                    } else {
                        currentIndex = right;
                    }
                }
            }
        }

        height = (int) (Math.log(maxIndex + 1) / Math.log(2)) + 1;
        count++;
    }

    /**
     * Expands the capacity of the underlying array when needed.
     */
    protected void expandCapacity() {
        T[] larger = (T[]) (new Object[tree.length * FACTOR]);

        for (int i = 0; i < tree.length; i++) {
            larger[i] = tree[i];
        }

        tree = larger;
    }

    @Override
    public T findMin() {
        if (isEmpty()) {
            return null;
        }

        int current = 0;
        int left = current * 2 + 1;

        while (left < tree.length && tree[left] != null) {
            current = left;
            left = current * 2 + 1;
        }

        return tree[current];
    }

    @Override
    public T findMax() {
        if (isEmpty()) {
            return null;
        }

        int current = 0;
        int right = current * 2 + 2;

        while (right < tree.length && tree[right] != null) {
            current = right;
            right = current * 2 + 2;
        }

        return tree[current];
    }

    @Override
    public T removeElement(T targetElement) throws ElementNotFoundException {
        //check if exists
        boolean found = false;
        for (int i = 0; i <= maxIndex && !found; i++) {
            if (tree[i] != null && tree[i].equals(targetElement)) {
                found = true;
            }
        }

        if (!found) {
            throw new ElementNotFoundException("Binary search tree");
        }

        //reconstruct the tree without the element
        ArrayBinarySearchTree<T> newTree = new ArrayBinarySearchTree<>();

        for (int i = 0; i <= maxIndex; i++) {
            if (tree[i] != null && !tree[i].equals(targetElement)) {
                newTree.addElement(tree[i]);
            }
        }

        //copy the newTree's state to this instance
        this.tree = newTree.tree;
        this.count = newTree.count;
        this.maxIndex = newTree.maxIndex;
        this.height = newTree.height;

        return targetElement;
    }

    @Override
    public void removeAllOccurrences(T targetElement) {
        boolean found = true;

        while (found) {
            found = false;
            for (int i = 0; i <= maxIndex && !found; i++) {
                if (tree[i] != null && tree[i].equals(targetElement)) {
                    try {
                        removeElement(targetElement);
                    } catch (ElementNotFoundException e) {

                    }
                    found = true;
                }
            }
        }
    }

    @Override
    public T removeMin() {
        if (isEmpty()) {
            return null;
        }

        T min = findMin();
        try {
            removeElement(min);
        } catch (ElementNotFoundException e) {

        }

        return min;
    }

    @Override
    public T removeMax() {
        if (isEmpty()) {
            return null;
        }

        T max = findMax();
        try {
            removeElement(max);
        } catch (ElementNotFoundException e) {

        }

        return max;
    }
}
