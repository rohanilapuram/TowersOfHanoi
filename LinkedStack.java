package towerofhanoi;
//Virginia Tech Honor Code Pledge:
//f
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of 
//those who do.
// -- Rohan Ilapuram (906566080)
import stack.StackInterface;
import java.util.EmptyStackException;

/**
 * implementation of StackInteface as LinkedStack
 * 
 * @author Rohan Ilapuram
 * @version 2015.04.21
 * 
 * @param <T>
 */
public class LinkedStack<T> implements StackInterface<T> {
    
    // ~ Fields ................................................................
    private int size;
    private Node topNode;
    
    /**
     * constructor to instantiate fields
     * 
     */
    public LinkedStack() {
        topNode = null;
        size = 0;
    }
    
    /** 
     * removes all entries in linked stack
     */
    @Override
    public void clear() {
        topNode = null;
        size = 0;   
    }
    
    /**
     * Checks if the stack is empty.
     * @return Returns true if the stack is empty.
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }
    
    /**
     * returns the item at the top of stack
     * @return entry on top
     */
    @Override
    public T peek() {
        if (size == 0) {
            throw new EmptyStackException();
        }
        return topNode.getData();
    }
    
    /**
     * Removes the item at the top of stack
     * @return entry on top
     */
    @Override
    public T pop() {
        if (size == 0) {
            throw new EmptyStackException();
        }
        T topNodeData = topNode.getData();
        topNode = topNode.getNextNode();
        size--;
        return topNodeData;
    }
    
    /**
     * adds an item to linkedStack
     * @param anEntry that need to be added
     * 
     */
    @Override
    public void push(T anEntry) {
        Node newNode = new Node(anEntry, topNode);
        //newNode.next = topNode;
        topNode = newNode;
        size++;
        
    }
    
    /**
     * Number of items in the stack.
     * @return The number of items in 
     *         the LinkedStack.
     */
    public int size() {
        return size;
    }
    
    /**
     * returns all the entries
     * @return String of all items in linked Stack
     */
    public String toString() {
        Node currentNode = topNode;
        
        StringBuilder result = new StringBuilder();
        result.append("[");
        while (currentNode != null) {
            result.append(currentNode.getData());
            currentNode = currentNode.getNextNode();
            if (currentNode != null) {
                result.append(", ");
            }   
        }
        result.append("]");
        return result.toString();
    }
    
    
    
    
    private class Node {
        
        private T data;
        private Node next;
        
        // @SuppressWarnings("unused")
        public Node(T entry, Node node) 
        { 
            this(entry); 
            this.setNextNode(node); 
        }
        
        public void setNextNode(Node node) {
            this.next = node;
            
        }

        public Node(T data) 
        { 
            this.data = data; 
        }
        
        // @SuppressWarnings("unused")
        public Node getNextNode() {
            return this.next;
        }
        
        public T getData() {
            return this.data;

        }
    }
}
