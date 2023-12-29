package towerofhanoi;

//Virginia Tech Honor Code Pledge:
//f
// As a Hokie, I will conduct myself with honor and integrity at all times.
// I will not lie, cheat, or steal, nor will I accept the actions of 
//those who do.
// -- Rohan Ilapuram (906566080)
import java.util.Observable;
import java.util.Observer;
import cs2.Button;
import cs2.Shape;
//import cs2.SquareShape;
import cs2.Window;
import cs2.WindowSide;
import java.awt.Color;
/**
 * 
 * @author  Rohan Ilapuram
 * @version 2015.04.21
 *
 */
@SuppressWarnings("deprecation")


public class PuzzleWindow implements Observer {
    
    private HanoiSolver game;
    private Shape left;
    private Shape right;
    private Shape middle;
    private Window window;
   
   
    public static final int WIDTH_FACTOR = 10 ;
    public static final int DISK_GAP = 8;
    public static final int DISK_HEIGHT = 10;
    
    
    /**
     * sleep
     */
    @SuppressWarnings("unused")
    private void sleep() {
        try {
            Thread.sleep(500);
        }
        catch (Exception e) {
        }
    }

    /**
     * creates solve botton
     * @param button solve button
     */
    public void clickedSolve(Button button) {
        button.disable();
        new Thread() {
            public void run() {
                game.solve();
            }
        }.start();
    }
    
    /**
     * update the position
     */
    @Override
    public void update(Observable o, Object arg) {
        if (arg.getClass() == Position.class) {
            Position position = (Position) arg;
            this.moveDisk(position);
            sleep();
            
        }
        
    }
   
    /**
     * movesDisk on frontEnd
     * @param position
     */
    @SuppressWarnings("unused")
    private void moveDisk(Position position) {
        Disk currentDisk = game.getTower(position).peek();
        Shape currentPole = null;
 
        switch (position) {
            case LEFT:
                currentPole = left;
                break;
            case MIDDLE:
                currentPole = middle;
                break;
            case RIGHT:
                currentPole = right;
                break;
            default:
                break;
        }
        
        int x = currentPole.getX() + (currentPole.getWidth() / 2) - (currentDisk.getWidth() / 2);
        int y = currentPole.getY() + currentPole.getHeight() - DISK_GAP- DISK_HEIGHT- game.getTower(position).size()*currentDisk.getHeight();
        
        currentDisk.moveTo(x, y);
        
    }
    
    /**
     * constructor for PuzzleWindow frontend 
     * @param game
     */
    public PuzzleWindow(HanoiSolver game) {
        this.game = game;
        game.addObserver(this);
        
        window = new Window();
        window.setTitle("Tower of Hanoi");
           
        int leftX = (window.getWidth() - 3 * WIDTH_FACTOR - 2 * 188) / 2;
        int middleX = leftX +  WIDTH_FACTOR + 188;
        int rightX = leftX +  2*(WIDTH_FACTOR + 188);
        
        
        left = new Shape(leftX, 50, WIDTH_FACTOR, 200, Color.ORANGE.darker());
        middle = new Shape(middleX, 50, WIDTH_FACTOR, 200, Color.ORANGE.darker());
        right = new Shape(rightX, 50, WIDTH_FACTOR, 200, Color.ORANGE.darker());
        
        
        
        for (int i = game.disks(); i > 0 ; i--) {
            Disk newDisk = new Disk(i*15);
            window.addShape(newDisk);
            game.getTower(Position.LEFT).push(newDisk);
            moveDisk(Position.LEFT);
        }
       
        window.addShape(left);
        window.addShape(right);
        window.addShape(middle);
        
        
        
        Button button = new Button();
        button.setTitle("solve");
        window.addButton(button, WindowSide.NORTH);
        button.onClick(this, "clickedSolve");
    }
    

}
