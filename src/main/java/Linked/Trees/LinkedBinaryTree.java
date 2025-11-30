package Linked.Trees;

import Classes.ArrayUnorderedList;
import Classes.Trees.BinaryTreeNode;
import Classes.CircularArrayQueue;

import Exceptions.ElementNotFoundException;

import Interfaces.BinaryTreeADT;
import Interfaces.QueueADT;
import java.util.Iterator;

/**
 *
 * @author ruben
 */
public class LinkedBinaryTree<T> implements BinaryTreeADT<T> {

    protected int count;
    protected BinaryTreeNode<T> root;

    /**
     * CREATES AN EMPTY BINARY TREE.
     */
    public LinkedBinaryTree() {
        this.count = 0;
        this.root = null;
    }

    /**
     * CREATES A BINARY TREE WITH THE SPECIFIED ELEMENT AS ITS ROOT.
     */
    public LinkedBinaryTree(T element) {
        this.count = 1;
        this.root = new BinaryTreeNode<>(element);
    }

    @Override
    public T getRoot() {
        if (root == null) {
            return null;
        }

        return root.getElement();
    }
    
    public BinaryTreeNode<T> getRootNode(){
        return root;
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
        BinaryTreeNode<T> current = findAgain(targetElement, root);

        if (current == null) {
            throw new ElementNotFoundException("Binary Tree");
        }

        return current.getElement();
    }

    /**
     * PRIVATE RECURSIVE METHOD TO SUPPORT FIND
     */
    private BinaryTreeNode<T> findAgain(T targetElement, BinaryTreeNode<T> next) {
        if (next == null) {
            return null;
        }

        if (next.getElement().equals(targetElement)) {
            return next;
        }

        BinaryTreeNode<T> temp = findAgain(targetElement, next.getLeft());

        if (temp == null) {
            temp = findAgain(targetElement, next.getRight());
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

    // ---------------------- TRAVESSIAS ---------------------------
    @Override
    public Iterator<T> iteratorInOrder() {
        ArrayUnorderedList<T> tempList = new ArrayUnorderedList<>();
        inorder(root, tempList);
        return tempList.iterator();
    }

    protected void inorder(BinaryTreeNode<T> node, ArrayUnorderedList<T> tempList) {
        if (node != null) {
            inorder(node.getLeft(), tempList);
            tempList.addToRear(node.getElement());
            inorder(node.getRight(), tempList);
        }
    }

    @Override
    public Iterator<T> iteratorPreOrder() {
        ArrayUnorderedList<T> tempList = new ArrayUnorderedList<>();
        preorder(root, tempList);
        return tempList.iterator();
    }

    protected void preorder(BinaryTreeNode<T> node, ArrayUnorderedList<T> tempList) {
        if (node != null) {
            tempList.addToRear(node.getElement());
            preorder(node.getLeft(), tempList);
            preorder(node.getRight(), tempList);
        }
    }

    @Override
    public Iterator<T> iteratorPostOrder() {
        ArrayUnorderedList<T> tempList = new ArrayUnorderedList<>();
        postorder(root, tempList);
        return tempList.iterator();
    }

    protected void postorder(BinaryTreeNode<T> node, ArrayUnorderedList<T> tempList) {
        if (node != null) {
            postorder(node.getLeft(), tempList);
            postorder(node.getRight(), tempList);
            tempList.addToRear(node.getElement());
        }
    }

    @Override
    public Iterator<T> iteratorLevelOrder() {
        ArrayUnorderedList<T> tempList = new ArrayUnorderedList<>();

        if (root == null) {
            return tempList.iterator();
        }

        QueueADT<BinaryTreeNode<T>> nodes = new CircularArrayQueue<>(); // queue of nodes
        nodes.enqueue(root); // starts in the root

        while (!nodes.isEmpty()) {
            BinaryTreeNode<T> node = nodes.dequeue(); // takes the next to visit

            if (node != null) {
                tempList.addToRear(node.getElement()); // visit it

                if (node.getLeft() != null) {
                    nodes.enqueue(node.getLeft()); // left son in the queue
                }
                if (node.getRight() != null) {
                    nodes.enqueue(node.getRight()); // right son in the queue
                }
            }
        }

        return tempList.iterator();
    }
}
