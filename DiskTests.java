package towerofhanoi;
//Virginia Tech Honor Code Pledge:
//f
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of 
//those who do.
// -- Rohan Ilapuram (906566080)

import student.TestCase;

/**
 * Tests for the Disk class.
 *
 * @author Rohan Ilapuram
 * @version 2015.04.21
 */
public class DiskTests extends TestCase {
    
    private Disk disk1;
    private Disk disk2;
    private Disk disk3;
    private Disk disk4;
    private String someString;
    
    /**
     * Creates brand new disks sets for each test method.
     */
    
    public void setUp() {
        disk1 = new Disk(5);
        disk2 = new Disk(5);
        disk3 = new Disk(6);
        disk4 = new Disk(4);
        someString = "someString";
           
    }
    
    // ----------------------------------------------------------
    /**
     * Test cases for compareTo() method
     */
    public void testCompareTo() {
        Exception exception = null;
        
        try {
            disk1.compareTo(null);
        }
        catch (Exception e) {
            exception = e;
        }
        
        assertNotNull(exception); 
        
        assertEquals(disk1.compareTo(disk2), 0);
        assertTrue(disk1.compareTo(disk3) < 0);
        assertTrue(disk1.compareTo(disk4) > 0);
    }
    
    // ----------------------------------------------------------
    /**
     * Test cases for toString() method
     */
    public void testToString() {
        assertEquals(disk1.toString(), "5");
    }
    
    // ----------------------------------------------------------
    /**
     * Test cases for equals() method
     */
    public void testEquals() {
        assertFalse(disk1.equals(someString));
        assertFalse(disk1.equals(null));
        assertTrue(disk1.equals(disk1));
        assertFalse(disk1.equals(disk3));
        assertTrue(disk1.equals(disk2));
        
    }
    
}
