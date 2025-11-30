package Linked.Trees;

import Classes.Trees.BinaryTreeNode;

import Exceptions.ElementNotFoundException;

import Interfaces.BinarySearchTreeADT;

/**
 *
 * @author ruben
 */
public class LinkedBinarySearchTree<T> extends LinkedBinaryTree<T> implements BinarySearchTreeADT<T> {

    /**
     * Creates an empty binary search tree.
     */
    public LinkedBinarySearchTree() {
        super();
    }

    /**
     * Creates a binary search with the specified element as its root.
     *
     * @param element the element that will be the root of the new binary search
     * tree
     */
    public LinkedBinarySearchTree(T element) {
        super(element);
    }

    @Override
    public void addElement(T element) {
        BinaryTreeNode<T> temp = new BinaryTreeNode<>(element);
        Comparable<T> comparableElement = (Comparable<T>) element;

        if (isEmpty()) {
            root = temp;
        } else {
            BinaryTreeNode<T> current = root;
            boolean added = false;

            while (!added) {
                if (comparableElement.compareTo(current.getElement()) < 0) {
                    // left
                    if (current.getLeft() == null) {
                        current.setLeft(temp);
                        added = true;

                    } else {
                        current = current.getLeft();
                    }
                } else {
                    // right - equal goes right as well
                    if (current.getRight() == null) {
                        current.setRight(temp);
                        added = true;
                    } else {
                        current = current.getRight();
                    }
                }
            }
        }
        count++;
    }

    @Override
    public T removeElement(T targetElement) throws ElementNotFoundException {
        T result = null;

        if (!isEmpty()) {
            if (((Comparable) targetElement).compareTo(root.getElement()) == 0) {
                //remove root
                result = root.getElement();
                root = replacement(root);
                count--;
            } else {
                BinaryTreeNode<T> current = root;
                BinaryTreeNode<T> parent = root;
                boolean found = false;

                if (((Comparable) targetElement).compareTo(root.getElement()) < 0) {
                    current = root.getLeft();
                } else {
                    current = root.getRight();
                }

                while (current != null && !found) {
                    if (targetElement.equals(current.getElement())) {
                        found = true;
                        result = current.getElement();
                        count--;

                        if (current == parent.getLeft()) {
                            parent.setLeft(replacement(current));
                        } else {
                            parent.setRight(replacement(current));
                        }
                    } else {
                        parent = current;

                        if (((Comparable) targetElement).compareTo(current.getElement()) < 0) {
                            current = current.getLeft();
                        } else {
                            current = current.getRight();
                        }
                    }
                }

                if (!found) {
                    throw new ElementNotFoundException("Binary search tree");
                }
            }
        }
        return result;
    }

    protected BinaryTreeNode<T> replacement(BinaryTreeNode<T> node) {
        BinaryTreeNode<T> result = null;

        // 1 - without any children
        if (node.getLeft() == null && node.getRight() == null) {
            result = null;
            // 2 - only left    
        } else if (node.getLeft() != null && node.getRight() == null) {
            result = node.getLeft();
            // 3 - only right
        } else if (node.getLeft() == null && node.getRight() != null) {
            result = node.getRight();

            // 4 - two children
        } else {
            BinaryTreeNode<T> current = node.getRight();
            BinaryTreeNode<T> parent = node;

            // finding inorder successor (more in the left of the subtree)
            while (current.getLeft() != null) {
                parent = current;
                current = current.getLeft();
            }

            // if the successor is right child of node
            if (node.getRight() == current) {
                current.setLeft(node.getLeft());
            } else {
                parent.setLeft(current.getRight());
                current.setRight(node.getRight());
                current.setLeft(node.getLeft());
            }

            result = current;
        }

        return result;
    }

    @Override
    public void removeAllOccurrences(T targetElement) {
        while (contains(targetElement)) {
            removeElement(targetElement);
        }
    }

    @Override
    public T findMin() {
        if (isEmpty()) {
            return null;
        }

        BinaryTreeNode<T> current = root;

        while (current.getLeft() != null) {
            current = current.getLeft();
        }

        return current.getElement();
    }

    @Override
    public T findMax() {
        if (isEmpty()) {
            return null;
        }

        BinaryTreeNode<T> current = root;

        while (current.getRight() != null) {
            current = current.getRight();
        }

        return current.getElement();
    }

    @Override
    public T removeMin() {
        if (isEmpty()) {
            return null;
        }

        BinaryTreeNode<T> current = root;
        BinaryTreeNode<T> parent = root;

        if (root.getLeft() == null) {
            // root is the smallest
            T result = root.getElement();
            root = root.getRight();
            count--;
            return result;
        }

        current = current.getLeft();

        while (current.getLeft() != null) {
            parent = current;
            current = current.getLeft();
        }

        T result = current.getElement();

        //if leaf
        if (current.getRight() == null) {
            parent.setLeft(null);
        } else {
            parent.setLeft(current.getRight());
        }

        count--;
        return result;
    }

    @Override
    public T removeMax() {
        if (isEmpty()) {
            return null;
        }

        BinaryTreeNode<T> current = root;
        BinaryTreeNode<T> parent = root;

        if (root.getRight() == null) {
            T result = root.getElement();
            root = root.getLeft();
            count--;
            return result;
        }

        current = current.getRight();

        while (current.getRight() != null) {
            parent = current;
            current = current.getRight();
        }

        T result = current.getElement();

        if (current.getLeft() == null) {
            parent.setRight(null);
        } else {
            parent.setRight(current.getLeft());
        }

        count--;
        return result;
    }
}
