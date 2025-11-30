package Tests.Trees;

import Classes.Trees.ArrayBinaryTree;

import java.util.Iterator;

/**
 *
 * @author ruben
 */
public class ArrayBinaryTreeTest {

    public static void main(String[] args) {
        ArrayBinaryTree<String> tree = new ArrayBinaryTree<>("A");

        tree.getArray()[1] = "B";
        tree.getArray()[2] = "C";
        tree.getArray()[3] = "D";
        tree.getArray()[4] = "E";

        tree.recalculateCount();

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

        System.out.println("LEVEL ORDER:");
        Iterator<String> it4 = tree.iteratorLevelOrder();
        while (it4.hasNext()) {
            System.out.print(it4.next() + " ");
        }
        System.out.println();
    }

}
