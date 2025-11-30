package Linked;

import Interfaces.QueueADT;
import Exceptions.EmptyQueueException;
import Classes.LinearNode;

/**
 *
 * @author ruben
 */
public class LinkedQueue<T> implements QueueADT<T> {
    private LinearNode<T> front;
    private LinearNode<T> rear;
    private int count;
    
    public LinkedQueue(){
        this.front = null;
        this.rear = null;
        this.count = 0;
    }
    
    @Override
    public void enqueue(T element){
        if(element == null){
            throw new IllegalArgumentException("Not allowed - element's null");
        }
        
        LinearNode<T> newNode = new LinearNode<>(element);
        
        if(isEmpty()){
            front = newNode;
        } else{
            rear.setNext(newNode);
        }
        
        rear = newNode;
        count++;
    }
    
    @Override
    public T dequeue(){
        if(isEmpty()){
            throw new EmptyQueueException("Queue is empty... error");
        }
        
        T result = front.getValue();
        front = front.getNext();
        count--;
        
        if(front == null){
            rear = null;
        }
        
        return result;
    }
    
    @Override
    public T first(){
        if(isEmpty()){
            throw new EmptyQueueException("Queue is empty... error");
        }
        return front.getValue();
    }
    
    @Override
    public boolean isEmpty(){
        return count == 0;
    }
    
    @Override
    public int size(){
        return count;
    }
    
    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder("[");
        for(LinearNode<T> n = front; n != null; n = n.getNext()){
            sb.append(n.getValue());
            if(n.getNext() != null){
                sb.append(", ");
            }
        }
        
        return sb.append("]").toString();
    }
    
    
}
