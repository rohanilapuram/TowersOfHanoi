package towerofhanoi;
// Virginia Tech Honor Code Pledge:
  //f
  // As a Hokie, I will conduct myself with honor and integrity at all times.
  // I will not lie, cheat, or steal, nor will I accept the actions of 
   //those who do.
  // -- Rohan Ilapuram (906566080)
/**
 * 
 * @author Rohan Ilapuram
 * @version 2015.04.21
 *
 */

public class ProjectRunner {
    
    /**
     * 
     * @param args number of disks to play hannoiTowers
     */
    public static void main(String[] args) {
        // TODO Auto-generated method stub
        int disks = 6;
        if (args.length == 1) {
            disks = Integer.parseInt(args[0]);
        }
        HanoiSolver game = new HanoiSolver(disks);
        PuzzleWindow pw = new PuzzleWindow(game);
        
        
    }

}
