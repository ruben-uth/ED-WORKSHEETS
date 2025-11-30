package Tests.Trees;

import Linked.Trees.LinkedBinarySearchTree;

import Exceptions.ElementNotFoundException;

import java.util.Iterator;

/**
 *
 * @author ruben
 */
public class LinkedBinarySearchTreeTest {

    public static void main(String[] args) {
        System.out.println("MAIN STARTED");
        LinkedBinarySearchTree<Integer> tree = new LinkedBinarySearchTree<Integer>();

        tree.addElement(10);
        tree.addElement(5);
        tree.addElement(15);
        tree.addElement(3);
        tree.addElement(7);
        tree.addElement(13);
        tree.addElement(18);
        tree.addElement(1);
        tree.addElement(6);
        tree.addElement(8);

        System.out.println("BST CREATED.\n");

        //TRAVESSIAS
        System.out.println("IN ORDER:");
        Iterator<Integer> itIn = tree.iteratorInOrder();
        while (itIn.hasNext()) {
            System.out.print(itIn.next() + " ");
        }
        System.out.println("\n");

        System.out.println("PRE ORDER:");
        Iterator<Integer> itPre = tree.iteratorPreOrder();
        while (itPre.hasNext()) {
            System.out.print(itPre.next() + " ");
        }
        System.out.println("\n");

        System.out.println("POST ORDER:");
        Iterator<Integer> itPost = tree.iteratorPostOrder();
        while (itPost.hasNext()) {
            System.out.print(itPost.next() + " ");
        }
        System.out.println("\n");

        System.out.println("LEVEL ORDER:");
        Iterator<Integer> itLevel = tree.iteratorLevelOrder();
        while (itLevel.hasNext()) {
            System.out.print(itLevel.next() + " ");
        }
        System.out.println("\n");

        //tests for the find's
        System.out.println("MINIMUM -> " + tree.findMin());
        System.out.println("MAXIMUM -> " + tree.findMax());
        System.out.println();

        //Remove min
        System.out.println("removeMin -> " + tree.removeMin());
        System.out.println("After the remove MIN, IN ORDER: ");
        itIn = tree.iteratorInOrder();
        while (itIn.hasNext()) {
            System.out.println(itIn.next() + " ");
        }
        System.out.println("\n");

        //Remove 10 - original root
        try {
            System.out.println("remove 10 -> " + tree.removeElement(10));
        } catch (ElementNotFoundException e) {
            System.out.println("Element 10 not found.");
        }

        System.out.println("After removing 10, IN ORDER:");
        itIn = tree.iteratorInOrder();
        while (itIn.hasNext()) {
            System.out.println(itIn.next() + " ");
        }
        System.out.println("\n");

        // removing all occurrences (and adding more 7s)
        tree.addElement(7);
        tree.addElement(7);

        System.out.println("After adding more 7s, IN ORDER:");
        itIn = tree.iteratorInOrder();
        while (itIn.hasNext()) {
            System.out.println(itIn.next() + " ");
        }
        System.out.println("\n");

        System.out.println("remove all occurrences of 7:");
        tree.removeAllOccurrences(7);

        System.out.println("After removing all occurrences of 7, IN ORDER:");
        itIn = tree.iteratorInOrder();
        while (itIn.hasNext()) {
            System.out.println(itIn.next() + " ");
        }
        System.out.println("\n");
    }


}
