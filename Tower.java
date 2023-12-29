package towerofhanoi;
//Virginia Tech Honor Code Pledge:
//f
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of
//those who do.
// -- Rohan Ilapuram (906566080)
/**
 * implementation of Simple ArrayBag
 * 
 * @author Rohan Ilapuram
 * @version 2015.04.21
 * 
 */
public class Tower extends LinkedStack<Disk> {
    
    private Position position;
    
    /**
     * constructor to instantiate fields
     * @param position tower position
     */
    public Tower(Position position) {
        super();
        this.position = position;
    }
    
    /**
     * returns the position of tower
     * @return Position of tower
     *       
     */
    public Position position() {
        return position;
    }
    
    /**
     * push a new disk onto tower
     * 
     * @param disk that need to be pushed
     * @throws IllegalArgumentException if disk pushed is null
     * @throws IllegalStateException if disk pushed is bigger 
     * than disk on top in tower
     */
    @Override
    public void push(Disk disk) {
        
        if (disk == null) {
            throw new IllegalArgumentException();
        }
        if (this.isEmpty() || this.peek().compareTo(disk) > 0) {
            super.push(disk);
        }
        else {
            throw new IllegalStateException();
        }
        
    }
}
