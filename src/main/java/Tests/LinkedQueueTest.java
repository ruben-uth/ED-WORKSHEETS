package Tests;

import Linked.LinkedQueue;
import Exceptions.EmptyQueueException;

/**
 *
 * @author ruben
 */
public class LinkedQueueTest {

    public static void main(String[] args) {
        LinkedQueue<String> queue1 = new LinkedQueue<>();

        queue1.enqueue("A");
        queue1.enqueue("B");
        queue1.enqueue("C");
        queue1.enqueue("D");
        queue1.enqueue("E");

        System.out.println("Initial Queue: " + queue1);
        System.out.println("1st element: " + queue1.first());

        System.out.println("Removed: " + queue1.dequeue());
        System.out.println("After being removed 1: " + queue1);

        queue1.enqueue("F");
        System.out.println("After adding F: " + queue1);

        while (!queue1.isEmpty()) {
            System.out.println("Dequeue -- " + queue1.dequeue());
        }

        System.out.println("is the queue empty?? answer -> " + queue1.isEmpty());

    }
}
