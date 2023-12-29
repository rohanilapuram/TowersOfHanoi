package towerofhanoi;
//Virginia Tech Honor Code Pledge:
//f
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of 
//those who do.
// -- Rohan Ilapuram (906566080)

import java.util.Observable;
/**
 * 
 * @author Rohan Ilapuram
 * @version 2015.04.21
 */
public class HanoiSolver extends Observable {
    
    private Tower left;
    private Tower right;
    private Tower middle;
    private int numDisks;
    
    /**
     * constructor to instantiate fields
     * @param numDisks number of disks for hanoi solver
     */
    public HanoiSolver(int numDisks) {
        this.numDisks = numDisks;
        left = new Tower(Position.LEFT);
        right = new Tower(Position.RIGHT);
        middle = new Tower(Position.MIDDLE);
    }
    
    /**
     * retun number of disks in a pole
     * @return int number of disks in the pole
     */
    public int disks() {
        return numDisks;
    }
    
    /**
     * return the tower
     * @param pos of tower that need to be returned
     * @return tower that was asked for
     */
    public Tower getTower(Position pos) {
       
        switch (pos) {
            
            case LEFT:
                return left;
            case MIDDLE:
                return middle;
            case RIGHT:
                return right;
            default:
                return middle;
        }
        
    }
    
    /**
     * return the String form of number of disks
     * on each tower
     * @return String number of disks each tower has
     */
    public String toString() {
        StringBuilder result = new StringBuilder();
        result.append(left.toString());
        result.append(middle.toString());
        result.append(right.toString());
        
        return result.toString();        
    }
    
    /**
     * 
     * @param source the start tower
     * @param destination the end tower
     * pushed the poped tower from source onto destination
     */
    @SuppressWarnings({ "deprecation" })
    private void move(Tower source, Tower destination) {
        destination.push(source.pop());
        setChanged();
        notifyObservers(destination.position());
    }
    
    /**
     * recurssive method to solve hanoi tower
     * @param currentDisks number of disks
     * @param startPole pole where disks need to be moved
     * @param tempPole auxilary pole to move towers deom start pole
     * to end
     * @param endPole destintion pole
     * 
     */
    @SuppressWarnings("unused")
    private void solveTowers(int currentDisks, Tower startPole, 
        Tower tempPole, Tower endPole) {
        if (currentDisks == 1) {
            move(startPole, endPole);
        }
        else {
            solveTowers(currentDisks - 1, startPole, endPole, tempPole);
            move(startPole, endPole);
            solveTowers(currentDisks - 1, tempPole, startPole, endPole);
        }
    }
     
    /**
     * 
     *  calls solveTowers() private method
     */
    public void solve() {
        this.solveTowers(numDisks, left, middle, right);
        
    }
    
    
}
