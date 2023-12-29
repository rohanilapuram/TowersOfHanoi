package towerofhanoi;
//Virginia Tech Honor Code Pledge:
//f
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of 
// those who do.
// -- Rohan Ilapuram (906566080)

import cs2.Shape;
//import student.TestableRandom;
import java.awt.Color;
import java.util.Random;

/**
 * @author Rohan Iilapuram
 * @version 2019.09.01
 */

public class Disk extends Shape implements Comparable<Disk> {

    
    // ~ Constructor ...........................................................
    /**
     * New Disk object.
     *@param width of disk needed
     */
    public Disk(int width) {
        super(0, 0, width, PuzzleWindow.DISK_HEIGHT);
        Random random = new Random();
       
        Color color = new Color(random.nextInt(256), 
            random.nextInt(256), random.nextInt(256));
        this.setBackgroundColor(color);
    }
    
    /**
     * compares two disks
     * @param otherDisk that need to compared with this disk 
     * @throws IllegalArgumentException if otherDisk is null
     * @return difference between two disks width 
     */
    @Override
    public int compareTo(Disk otherDisk) {
        
        if (otherDisk == null) {
            throw new IllegalArgumentException("disk being compared is null");
        }
        
        
        return this.getWidth() - otherDisk.getWidth();
    }
    
    /**
     * return width of disk as String
     * @return width of disk as type String
     */
    public String toString() {
        return Integer.toString(this.getWidth());
    }
    
    /**
     * checks if two disks are same
     * @param obj disk that is needed to be compared
     * @return boolean true if two disks are same false otherwise
     */
    public boolean equals(Object obj) {
        if (!(obj instanceof Disk)) {
            return false;
        }
        Disk otherDisk = (Disk) obj;
        return getWidth() == otherDisk.getWidth();
    }
}
