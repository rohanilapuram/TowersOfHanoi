
package towerofhanoi;
// Virginia Tech Honor Code Pledge:
  //f
  // As a Hokie, I will conduct myself with honor and integrity at all times.
  // I will not lie, cheat, or steal, nor will I accept the actions of 
  //those who do.
  // -- Rohan Ilapuram (906566080)

import student.TestCase;


/**
 * Tests for the HanoiSolver class.
 *
 * @author Rohan Ilapuram
 * @version 2015.04.21
 */

public class HanoiSolverTests extends TestCase {
    
    private HanoiSolver game;
    private Tower left;
    private Tower right;
    private Tower middle;
    
    
    /**
     * Setups the game ad towers to test HanoiSolver Class
     */
    public void setUp()
    {
        game = new HanoiSolver(5);  
        left = new Tower(Position.LEFT);
        right = new Tower(Position.RIGHT);
        middle = new Tower(Position.MIDDLE);
        
        for (int i = game.disks() ; i > 0; i--) {
            game.getTower(Position.LEFT).push(new Disk(i));
        }
    }
    
    /**
     * Test cases for disks() method
     */
    public void testDisks() {
        assertEquals(game.disks(), 5);
        
            
    }
    
    /**
     * Test cases for getTower() method
     */
    public void testGetTower() {
        Tower tower1 = game.getTower(Position.LEFT);
        Tower tower2 = game.getTower(Position.MIDDLE);
        Tower tower3 = game.getTower(Position.RIGHT);
        Tower tower4 = game.getTower(Position.DEFAULT);
        
        assertEquals(tower1.position(), left.position());
        assertEquals(tower2.position(), middle.position());
        assertEquals(tower3.position(), right.position());
        assertEquals(tower4.position(), middle.position());
    }
    
    
    /**
     * Test cases for solve() method
     */
    public void testSolve() {
        
        assertEquals(game.toString(), "[1, 2, 3, 4, 5][][]");
        game.solve();
        //System.out.println(game.getTower(Position.LEFT).size());
        assertTrue(game.getTower(Position.LEFT).isEmpty());
        assertEquals(game.getTower(Position.RIGHT).size(), game.disks());
        assertEquals(game.toString(), "[][][1, 2, 3, 4, 5]");
    }
    
}
