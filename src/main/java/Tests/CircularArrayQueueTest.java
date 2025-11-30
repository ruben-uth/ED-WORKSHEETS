package Tests;

import Classes.CircularArrayQueue;

/**
 *
 * @author ruben
 */
public class CircularArrayQueueTest {
    public static void main(String[] args) {
        CircularArrayQueue<String> queue = new CircularArrayQueue<>(4);
        
        queue.enqueue("A");
        queue.enqueue("B");
        queue.enqueue("C");
        queue.enqueue("D");
        
        System.out.println("Initial queue: " + queue);
        System.out.println("First element - " + queue.first());
        
        System.out.println("Removed: " + queue.dequeue());
        System.out.println("Queue after the removalc - " + queue);
        
        queue.enqueue("E");
        queue.enqueue("G");
        System.out.println("Queue after adding E and G: " + queue);
        
        while(!queue.isEmpty()){
            System.out.println("Dropping  - " + queue.dequeue());
        }
        
        System.out.println("Is queue empty? answer: " + queue.isEmpty());
    }
    
}
