package towerofhanoi;
//Virginia Tech Honor Code Pledge:
//f
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of 
//those who do.
// -- Rohan Ilapuram (906566080)
import student.TestCase;

/**
 * Tests for the DLinkedDeque class.
 *
 * @author Rohan Ilapuram
 * @version 2015.04.21
 */
public class LinkedStackTests extends TestCase {
    
    private LinkedStack<String> stack1;
    
    /**
     * Creates two brand new stack for each test method.
     */
    public void setUp() {
        stack1 = new LinkedStack<String>();
        stack1.push("item1");
        stack1.push("item2");
    }
    
    // ----------------------------------------------------------
    /**
     * Test cases for clear() method
     */
    public void testClear() {
        stack1.clear();
        assertTrue(stack1.isEmpty());
        assertEquals(stack1.size(), 0);
    }
    
    // ----------------------------------------------------------
    /**
     * Test cases for isEmpty() method
     */
    public void testIsEmpty() {
        assertFalse(stack1.isEmpty());
        stack1.clear();
        assertTrue(stack1.isEmpty());     
    }
    
    // ----------------------------------------------------------
    /**
     * Test cases for peek() method
     */
    public void testPeek() {
        assertEquals(stack1.peek(), "item2");
        
        stack1.clear();
        
        Exception exception = null;
        try {
            stack1.peek();
        } 
        catch (Exception e) {
            exception = e;
        }
        assertNotNull(exception);
    }
    
    // ----------------------------------------------------------
    /**
     * Test cases for pop() method
     */
    public void testPop() {
        assertEquals(stack1.pop(), "item2");
        
        stack1.clear();
        
        Exception exception = null;
        try {
            stack1.pop();
        } 
        catch (Exception e) {
            exception = e;
        }
        assertNotNull(exception);
    }
   
    // ----------------------------------------------------------
    /**
     * Test cases for push() method
     */
    public void testPush() {
        stack1.push("item3");
        
        assertEquals(stack1.peek(), "item3");
        assertEquals(stack1.size(), 3);
    }
    
    // ----------------------------------------------------------
    /**
     * Test cases for size() method
     */
    public void testSize() {
        assertEquals(stack1.size(), 2);
        stack1.clear();
        assertEquals(stack1.size(), 0);
    }
    
    // ----------------------------------------------------------
    /**
     * Test cases for toString() method
     */
    public void testToString() {
        assertEquals(stack1.toString(), "[item2, item1]");
        
    }
    
    
    

}
