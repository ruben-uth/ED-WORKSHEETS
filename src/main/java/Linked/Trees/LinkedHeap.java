package Linked.Trees;

import Classes.Trees.BinaryTreeNode;

import Exceptions.EmptyCollectionException;

import Interfaces.HeapADT;

/**
 *
 * @author ruben
 */
/**
 * Heap implements a heap.
 *
 */
public class LinkedHeap<T> extends LinkedBinaryTree<T> implements HeapADT<T> {

    public HeapNode<T> lastNode;

    public LinkedHeap() {
        super();
    }

    /**
     * Adds the specified element to this heap in the appropriate position
     * according to its key value Note that equal elements are added to the
     * right.
     *
     * @param obj the element to be added to this head
     */
    public void addElement(T obj) {
        HeapNode<T> node = new HeapNode<T>(obj);

        if (root == null) {
            root = node;
        } else {
            HeapNode<T> nextParent = getNextParentAdd();

            if (nextParent.getLeft() == null) {
                nextParent.setLeft(node);
            } else {
                nextParent.setRight(node);
            }

            node.parent = nextParent;
        }

        lastNode = node;
        count++;

        if (count > 1) {
            heapifyAdd();
        }
    }

    /**
     * Returns the node that will be the parent of the new node
     *
     * @return the node that will be a parent of the new node
     */
    private HeapNode<T> getNextParentAdd() {
        HeapNode<T> result = lastNode;

        while ((result != root) && (result.parent.getLeft() != result)) {
            result = result.parent;
        }

        if (result != root) {
            //if father doesn't have a right son
            if (result.parent.getRight() == null) {
                result = result.parent;
            } else {
                // going to the right son and getting down always by the left
                result = (HeapNode<T>) result.parent.getRight();
                while (result.getLeft() != null) {
                    result = (HeapNode<T>) result.getLeft();
                }
            }
        } else {
            // we are in the root -> getting down by the left
            while (result.getLeft() != null) {
                result = (HeapNode<T>) result.getLeft();
            }
        }

        return result;
    }

    /**
     * Reorders this heap after adding a node.
     */
    private void heapifyAdd() {
        T temp;
        HeapNode<T> next = lastNode;

        temp = next.getElement();

        while ((next != root) && (((Comparable) temp).compareTo(next.parent.getElement()) < 0)) {
            next.setElement(next.parent.getElement());
            next = next.parent;
        }

        next.setElement(temp);
    }

    /**
     * Remove the element with the lowest value in this heap and returns a
     * reference to it.
     *
     * Throws an EmptyCollectionException if the heap is empty.
     *
     * @return the elemtn with the lowest value in this heap
     * @throws EmptyCollectionException if the heap is empty.
     */
    public T removeMin() throws EmptyCollectionException {
        if (isEmpty()) {
            throw new EmptyCollectionException("Empty heap");
        }

        // root = minimum
        HeapNode<T> rootNode = (HeapNode<T>) root;
        T minElement = rootNode.getElement();

        if (count == 1) {
            root = null;
            lastNode = null;
        } else {
            HeapNode<T> nextLast = getNewLastNode();

            // turning off lastNode of the parent
            if (lastNode.parent.getLeft() == lastNode) {
                lastNode.parent.setLeft(null);
            } else {
                lastNode.parent.setRight(null);
            }

            //moving lastNode element to the root
            rootNode.setElement(lastNode.getElement());

            //refreshing lastNode
            lastNode = nextLast;

            //reorder heap
            heapifyRemove();
        }

        count--;
        return minElement;
    }

    /**
     * Returns the node that will be the new last node after a remove.
     *
     * @return the node that will be the new last node after a remove
     */
    private HeapNode<T> getNewLastNode() {
        HeapNode<T> result = lastNode;

        while ((result != root) && (result.parent.getLeft() == result)) {
            result = result.parent;
        }

        if (result != root) {
            result = (HeapNode<T>) result.parent.getLeft();
        }

        while (result.getRight() != null) {
            result = (HeapNode<T>) result.getRight();
        }

        return result;
    }

    /**
     * Reorders this heap after removing the root element.
     */
    private void heapifyRemove() {
        T temp;
        HeapNode<T> node = (HeapNode<T>) root;
        HeapNode<T> left = (HeapNode<T>) node.getLeft();
        HeapNode<T> right = (HeapNode<T>) node.getRight();
        HeapNode<T> next;

        if ((left == null) && (right == null)) {
            next = null;
        } else if (left == null) {
            next = right;
        } else if (right == null) {
            next = left;
        } else if (((Comparable) left.getElement()).compareTo(right.getElement()) < 0) {
            next = left;
        } else {
            next = right;
        }

        temp = node.getElement();

        while ((next != null) && (((Comparable) next.getElement()).compareTo(temp)) < 0) {
            node.setElement(next.getElement());
            node = next;
            left = (HeapNode<T>) node.getLeft();
            right = (HeapNode<T>) node.getRight();

            if ((left == null) && (right == null)) {
                next = null;
            } else if (left == null) {
                next = right;
            } else if (right == null) {
                next = left;
            } else if (((Comparable) left.getElement()).compareTo(right.getElement()) < 0) {
                next = left;
            } else {
                next = right;
            }
        }
        node.setElement(temp);
    }

    @Override
    public T findMin() {
        if (isEmpty()) {
            throw new EmptyCollectionException("Empty heap");
        }

        return ((BinaryTreeNode<T>) root).getElement();
    }
}
