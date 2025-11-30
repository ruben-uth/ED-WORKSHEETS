/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Tests;

import Exceptions.EmptyStackException;
import Classes.ArrayStack;
/**
 *
 * @author ruben
 */
public class ArrayStackTest {

    public static void main(String[] args) {
        ArrayStack<Integer> stack = new ArrayStack<>(); // creates with default capacity -> no argument provided

        System.out.println("Initial: " + stack + " | size = " + stack.size() + " | empty - " + stack.isEmpty()); // initial state

        for (int i = 0; i <= 20; i++) { // forcing the stack to expand the capacity the size (the default one is 15 so...)
            stack.push(i);
        }

        System.out.println("After the 20 push's: " + stack + " | size = " + stack.size() + " | empty - " + stack.isEmpty()); // stack's state after the push

        //trying to empty all the stack
        while(!stack.isEmpty()){
            System.out.println(stack.pop());
            if(!stack.isEmpty()){
                System.out.println(" ");
            }
        }
        System.out.println();
        
        System.out.println("Empty stack: " + stack + " | size = " + stack.size() + " | empty - " + stack.isEmpty());
        
        try {
            stack.pop();
        } catch (EmptyStackException e) {
            System.out.println("Stack is empty");
        }
        
        
        //trying with strings
        ArrayStack<String> stack2 =  new ArrayStack<>(4);
        
        stack2.push("ISTO");
        stack2.push("É");
        stack2.push("DEMASIADO");
        stack2.push("BORING");
        stack2.push("MAS");
        stack2.push("BOM");
        
        System.out.println("Strings: " + stack2 + " | size: " + stack2.size());
    }
    
}
