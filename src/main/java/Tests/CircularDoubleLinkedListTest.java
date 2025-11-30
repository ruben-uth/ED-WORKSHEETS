package Tests;

import Exceptions.EmptyCollectionException;
import Exceptions.ElementNotFoundException;
import Exceptions.NoNextElementException;

import Linked.CircularDoubleLinkedList;

import java.util.Iterator;

/**
 *
 * @author ruben
 */
// ----------------- FICHA 6 - EX 5
public class CircularDoubleLinkedListTest {

    public static void main(String[] args) {
        CircularDoubleLinkedList<Integer> list = new CircularDoubleLinkedList<>();
        
        System.out.println("Is it empty? " + list.isEmpty());
        System.out.println("Initial size: " + list.size());
        System.out.println();
        
        //----------------------- ADD YO FRONT - REAR
        list.addToFront(20);
        list.addToRear(16);
        list.addToRear(27);
        list.addToRear(92);
        
        System.out.println("List -> " + list);
        System.out.println("Size: " + list.size());
        System.out.println("First -> " + list.first());
        System.out.println("Last -> " + list.last());
        System.out.println();
        
        //------------------------- ITERATOR
        System.out.println("Iterator elements:");
        Iterator<Integer> it = list.iterator();
        while(it.hasNext()){
            System.out.println(it.next());
        }
        System.out.println();
        
        //------------------------- CONTAINS
        System.out.println("Contains 27? " + list.contains(27));
        System.out.println("Contains 100? " + list.contains(100));
        System.out.println();
        
        //-------------------------- REMOVALS
        try{
            System.out.println("Remove first -> " + list.removeFirst());
            System.out.println("List -> " + list);
            System.out.println("Size: " + list.size());
            System.out.println();
            
            System.out.println("Remove last -> " + list.removeLast());
            System.out.println("List -> " + list);
            System.out.println("Size: " + list.size());
            System.out.println();
            
            System.out.println("Remove element 16 -> " + list.remove(16));
            System.out.println("List -> " + list);
            System.out.println("Size: " + list.size());
            System.out.println();
          
        } catch (EmptyCollectionException | ElementNotFoundException e){
            System.out.println("Unexcepected exception: " + e.getMessage());
        } 
    }
}
