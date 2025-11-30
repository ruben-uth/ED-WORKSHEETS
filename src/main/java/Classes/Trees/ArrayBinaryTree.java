package Classes.Trees;

import Classes.ArrayUnorderedList;
import Classes.CircularArrayQueue;
import Interfaces.BinaryTreeADT;
import Interfaces.QueueADT;

import Exceptions.ElementNotFoundException;

import java.util.Iterator;

/**
 *
 * @author ruben
 */
public class ArrayBinaryTree<T> implements BinaryTreeADT<T> {

    protected int count;
    protected T[] tree;
    private final int CAPACITY = 50;

    /**
     * CREATES AN EMPTY BINARY TREE
     */
    public ArrayBinaryTree() {
        this.count = 0;
        this.tree = (T[]) new Object[CAPACITY];
    }

    /**
     * CREATES A BINARY TREE WITH THE SPECIFIED ELEMENTS AS ITS ROOT
     *
     * @param element the element which will become the root of the new tree
     */
    public ArrayBinaryTree(T element) {
        this.count = 1;
        this.tree = (T[]) new Object[CAPACITY];
        this.tree[0] = element;
    }

    @Override
    public T getRoot() {
        if (count == 0 || tree[0] == null) {
            return null;
        }
        return tree[0];
    }

    public T[] getArray() {
        return tree;
    }

    /**
     * RECALCULATES THE COUNTER OF ELEMENTS AUTOMATICALLY IN BASE OF THE NON-NULL POSITIONS IN THE ARRAY
     */
    public void recalculateCount() {
        int c = 0;
        for (int i = 0; i < tree.length; i++) {
            if (tree[i] != null) {
                c++;
            }
        }
        this.count = c;
    }

    @Override
    public boolean isEmpty() {
        return (count == 0);
    }

    @Override
    public int size() {
        return count;
    }

    @Override
    public boolean contains(T targetElement) {
        try {
            find(targetElement);
            return true;
        } catch (ElementNotFoundException e) {
            return false;
        }
    }

    @Override
    public T find(T targetElement) throws ElementNotFoundException {
        T temp = null;
        boolean found = false;

        for (int ct = 0; ct < count && !found; ct++) {
            if (targetElement.equals(tree[ct])) {
                found = true;
                temp = tree[ct];
            }
        }

        if (!found) {
            throw new ElementNotFoundException("Binary Tree");
        }

        return temp;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Iterator<T> it = iteratorInOrder();

        sb.append("[");
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }

        sb.append("]");
        return sb.toString();
    }

    // ------------------------  TRAVESSIAS --------------------------
    @Override
    public Iterator<T> iteratorInOrder() {
        ArrayUnorderedList<T> tempList = new ArrayUnorderedList<>();
        inorder(0, tempList);
        return tempList.iterator();
    }

    protected void inorder(int node, ArrayUnorderedList<T> tempList) {
        if (node < tree.length && tree[node] != null) {
            inorder(node * 2 + 1, tempList);
            tempList.addToRear(tree[node]);
            inorder((node + 1) * 2, tempList);
        }
    }

    @Override
    public Iterator<T> iteratorPreOrder() {
        ArrayUnorderedList<T> tempList = new ArrayUnorderedList<>();
        preorder(0, tempList);
        return tempList.iterator();
    }

    protected void preorder(int node, ArrayUnorderedList<T> tempList) {
        if (node < tree.length && tree[node] != null) {
            tempList.addToRear(tree[node]);
            inorder(node * 2 + 1, tempList);
            inorder((node + 1) * 2, tempList);
        }
    }

    @Override
    public Iterator<T> iteratorPostOrder() {
        ArrayUnorderedList<T> tempList = new ArrayUnorderedList<>();
        postorder(0, tempList);
        return tempList.iterator();
    }

    protected void postorder(int node, ArrayUnorderedList<T> tempList) {
        if (node < tree.length && tree[node] != null) {
            inorder(node * 2 + 1, tempList); //left son
            inorder((node + 1) * 2, tempList); //right son
            tempList.addToRear(tree[node]); //visit node
        }
    }

    @Override
    public Iterator<T> iteratorLevelOrder() {
        ArrayUnorderedList<T> tempList = new ArrayUnorderedList<>();

        if (count == 0 || tree[0] == null) {
            return tempList.iterator();
        }

        QueueADT<Integer> nodes = new CircularArrayQueue<>();
        nodes.enqueue(0); // starts with the root

        while (!nodes.isEmpty()) {
            int index = nodes.dequeue();

            if (index < tree.length && tree[index] != null) {
                tempList.addToRear(tree[index]); // visits node

                int left = index * 2 + 1;
                int right = (index + 1) * 2;

                if (left < tree.length && tree[left] != null) {
                    nodes.enqueue(left);
                }

                if (right < tree.length && tree[right] != null) {
                    nodes.enqueue(right);
                }
            }
        }

        return tempList.iterator();
    }

}
