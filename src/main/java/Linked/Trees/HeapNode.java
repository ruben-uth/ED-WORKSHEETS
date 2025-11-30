package Linked.Trees;

import Classes.Trees.BinaryTreeNode;

/**
 *
 * @author ruben
 */
public class HeapNode<T> extends BinaryTreeNode<T> {

    protected HeapNode<T> parent;

    /**
     * Creates a new Heap node with the specified data.
     *
     * @param obj the data to be contained within the new heap nodes
     */
    public HeapNode(T obj) {
        super(obj);
        parent = null;
    }

    public HeapNode<T> getParent() {
        return parent;
    }

    public void setParent(HeapNode<T> parent) {
        this.parent = parent;
    }
}
