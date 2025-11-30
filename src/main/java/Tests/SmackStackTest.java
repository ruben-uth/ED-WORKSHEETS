package Tests;

import Classes.SmackStack;

/**
 *
 * @author ruben
 */
// ---------- ficha 6 - revisões
public class SmackStackTest {

    public static void main(String[] args) {

        SmackStack<Integer> stack = new SmackStack<>();

        System.out.println("Is it empty? " + stack.isEmpty());
        System.out.println("Initial size: " + stack.size());
        System.out.println();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);

        System.out.println("Stack -> " + stack);
        System.out.println("Size: " + stack.size());
        System.out.println("Peek -> " + stack.peek());
        System.out.println();

        Integer bottom = stack.smack();
        System.out.println("Smacked (base) -> " + bottom);
        System.out.println("Stack after the smack operation -> " + stack);
        System.out.println("Size: " + stack.size());
        System.out.println();

        System.out.println("Pop -> " + stack.pop());
        System.out.println("Stack -> " + stack);
        System.out.println();

        System.out.println("Smacked (base) -> " + stack.smack());
        System.out.println("Final stack -> " + stack);
        System.out.println("Final size: " + stack.size());

    }

}
