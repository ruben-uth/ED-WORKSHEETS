package Tests;
import Linked.LinkedStack;

/**
 *
 * @author ruben
 */
public class LinkedStackTest {
    
    public static void main(String[] args) {
        LinkedStack<Integer> s = new LinkedStack<>();
        
        for(int i = 0; i <= 5; i++){
            s.push(i);
        }
        
        System.out.println("peek = " + s.peek());
        
        while(!s.isEmpty()){
            System.out.println(s.pop() + " ");
        }
        
        System.out.println();
    }
    
}
