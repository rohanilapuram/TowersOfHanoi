package towerofhanoi;
//Virginia Tech Honor Code Pledge:
//f
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of 
//those who do.
// -- Rohan Ilapuram (906566080)

import student.TestCase;

/**
 * Tests for the Tower class.
 *
 * @author Rohan Ilapuram
 * @version 2015.04.21
 */

public class TowerTests extends TestCase {
    
    private Tower tower1;
    private Disk disk1;
    private Disk disk2;
    private Disk disk3;
    
    /**
     * Creates brand new, empty tower for each test method.
     */
    public void setUp() {
        tower1 = new Tower(Position.LEFT);
        disk1 = new Disk(5);
        disk2 = new Disk(6);
        disk3 = new Disk(4);
    }
    
    // ----------------------------------------------------------
    /**
     * Test cases for position() method
     */
    public void testPosition() {
        assertEquals(tower1.position(), Position.LEFT);
    }
    
    // ----------------------------------------------------------
    /**
     * Test cases for push() method
     */
    public void testPush() {
        Exception exception = null;
        
        try {
            tower1.push(null);
        }
        catch (Exception e) {
            exception = e;
        }
        assertNotNull(exception);
        
        tower1.push(disk1);
        assertEquals(tower1.size(), 1);
        
        tower1.push(disk3);
        assertEquals(tower1.size(), 2);
        
        Exception exception1 = null;
        
        try {
            tower1.push(disk2);
        }
        catch (Exception e1) {
            exception1 = e1;
        }
        assertNotNull(exception1);
        
    }
    

}
