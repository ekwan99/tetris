/**
 * Tetris is the class the oversees the implementation of the Tetrad class
 * on the grid. This controls the functionality of the Tetris game. The game
 * consists of falling tetrads that can be controlled by the player's
 * arrow keys, and rows that are filled are cleared.
 *
 * @author Emily Kwan
 * @version January 11, 2022
 */
public class Tetris implements ArrowListener
{
    // instance variables - replace the example below with your own
    private MyBoundedGrid<Block> grid;
    private BlockDisplay blockDisplay;
    private Tetrad tetrad;
    private int level;
    private int totalCleared;
    private int score;
    private int rowsClearedForLevel;
    /**
     * Constructor for objects of class Tetris
     */
    public Tetris()
    {
        // initialise instance variables
        grid = new MyBoundedGrid<Block>(20, 10);
        blockDisplay = new BlockDisplay(grid);
        blockDisplay.setTitle("Tetris");
        blockDisplay.setArrowListener(this);  
        tetrad = new Tetrad(grid);
        level = 1;
        totalCleared = 0;
        score = 0;
        rowsClearedForLevel = 0;
    }

    @Override
    /**
     * Rotates the tetrad when the up arrow is pressed.
     */
    public void upPressed()
    {
        
        tetrad.rotate();
        
        blockDisplay.showBlocks();
    }

    @Override
    /**
     * Moves the tetrad down when the down arrow is pressed.
     */
    public void downPressed()
    {
        tetrad.translate(1,0);
        blockDisplay.showBlocks();
    }

    @Override
    /**
     * Moves the tetrad right when the right arrow is pressed.
     */
    public void rightPressed()
    {
        tetrad.translate(0, 1);
        blockDisplay.showBlocks();
    }

    @Override
    /**
     * Moves the tetrad left when the left arrow is pressed.
     */
    public void leftPressed()
    {
        tetrad.translate(0,-1);
        blockDisplay.showBlocks();
    }

    @Override
    /**
     * Moves the tetrad as far down as it can when the space key is pressed.
     */
    public void spacePressed()
    {
        while(tetrad.translate(1, 0))
            blockDisplay.showBlocks();
    }

    /**
     * Controls the overall functionality of the game by creating tetrads
     * and clearing completed rows.
     */
    public void play()
    {
        try
        {
            //Pause for 1000 milliseconds.
            Thread.sleep(10000);
        }   
        catch(InterruptedException e)
        {
            //ignore
        }
        while(tetrad!=null && tetrad.translate(1,0))
        {
            blockDisplay.showBlocks();
            try
            {
                //Pause for 1000 milliseconds.
                Thread.sleep(1000-(250*level));
            }   
            catch(InterruptedException e)
            {
                //ignore
            }
        }
        clearCompletedRows();
        tetrad = new Tetrad(grid);
        blockDisplay.showBlocks();
        try
        {
            //Pause for 1000 milliseconds.
            Thread.sleep(250);
        }   
        catch(InterruptedException e)
        {
            //ignore
        }
    }

    /**
     * Returns if the given row is filled. This is a helper 
     * method for clearCompletedRows()
     * 
     * @param row the row to be checked
     * @return true if the row is filled; otherwise,
     *         false
     */
    private boolean isCompletedRow(int row)
    {
        for(int i = 0; i < grid.getNumCols(); i++)
        {
            Location toCheck = new Location(row, i);
            if(grid.get(toCheck)==null)
                return false;
        }
        return true;
    }

    /**
     * Clears the given row and moves the rest of the blocks down. 
     * This is a helper method for clearCompletedRows()
     * 
     * @param row the row to be cleared
     */
    private void clearRow(int row)
    {
        for(int col = 0; col < grid.getNumCols(); col++)
        {
            Location loc = new Location(row, col);
            if(grid.get(loc)!=null)
                grid.get(loc).removeSelfFromGrid();
        }
        for(int r = row - 1; r>=0; r--)
        {
            for(int c = 0; c < grid.getNumCols(); c++)
            {
                Location loc1 = new Location(r, c);
                Location moveToLoc = new Location(r+1, c);
                if(grid.get(loc1)!=null)
                    grid.get(loc1).moveTo(moveToLoc);
            }
        }

    }

    /**
     * Goes through the grid and sees if there are any completed rows.
     * If there are, they are cleared.
     * 
     */
    public void clearCompletedRows()
    {
        int completedAtOnce = 0;
        for(int row = 0; row < grid.getNumRows(); row++)
        {
            if(isCompletedRow(row))
            {
                clearRow(row);
                completedAtOnce++;
                rowsClearedForLevel++;
            }
            if(rowsClearedForLevel>=10)
            {
                level++;
                rowsClearedForLevel%=10;
            }
            if(completedAtOnce == 1)
            {
                score+=40*(level);
                totalCleared++;
                completedAtOnce = 0;
            }
            else if(completedAtOnce == 2)
            {
                score+=100*(level);
                totalCleared+=2;
                completedAtOnce = 0;
            }
            else if(completedAtOnce == 3)
            {
                score+=300*(level);
                totalCleared+=3;
                completedAtOnce = 0;
            }
            else if(completedAtOnce == 4)
            {
                score+=1200*(level);
                totalCleared+=4;
                completedAtOnce = 0;
            }
            blockDisplay.setTitle("Level: " + level + " Score: " + score 
                + " Cleared: " + totalCleared);
        }
    }

    /**
     * Runs the test that helps students verify whether the code
     * for Tetris and Tetrad are working correctly.
     * 
     * @param args  the information from the command line
     */
    public static void main(String[] args)
    {
        Tetris test = new Tetris();
        while(true)
        {
            test.play();
        }

    }
}
