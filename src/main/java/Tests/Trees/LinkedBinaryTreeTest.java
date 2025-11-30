package Tests.Trees;

import Linked.Trees.LinkedBinaryTree;
import Classes.Trees.BinaryTreeNode;

import java.util.Iterator;

/**
 *
 * @author ruben
 */
public class LinkedBinaryTreeTest {

    public static void main(String[] args) {
        LinkedBinaryTree<String> tree = new LinkedBinaryTree<>("A"); // creating tree with the root
        BinaryTreeNode<String> root = tree.getRootNode();

        root.setLeft(new Classes.Trees.BinaryTreeNode<>("B"));
        root.setRight(new Classes.Trees.BinaryTreeNode<>("C")); // manually because there isn't any add method

        root.getLeft().setLeft(new Classes.Trees.BinaryTreeNode<>("D"));
        root.getLeft().setRight(new Classes.Trees.BinaryTreeNode<>("E"));

        System.out.println("IN ORDER:");
        Iterator<String> it1 = tree.iteratorInOrder();
        while (it1.hasNext()) {
            System.out.print(it1.next() + " ");
        }
        System.out.println();

        System.out.println("PRE ORDER:");
        Iterator<String> it2 = tree.iteratorPreOrder();
        while (it2.hasNext()) {
            System.out.print(it2.next() + " ");
        }
        System.out.println();

        System.out.println("POST ORDER:");
        Iterator<String> it3 = tree.iteratorPostOrder();
        while (it3.hasNext()) {
            System.out.print(it3.next() + " ");
        }
        System.out.println();

        System.out.println("level ORDER:");
        Iterator<String> it4 = tree.iteratorLevelOrder();
        while (it4.hasNext()) {
            System.out.print(it4.next() + " ");
        }
        System.out.println();

    }
}
