import java.awt.Color;
import java.util.*;
/**
 * The tetrads are the blocks that are featured in the Tetris game.
 *
 * @author Emily Kwan
 * @version January 11, 2022
 */
public class Tetrad
{
    // instance variables - replace the example below with your own
    private Block[] blocks = new Block[4];
    private MyBoundedGrid<Block> grid;
    private int shape;
    /**
     * Constructor for objects of class Tetrad
     * 
     * @param grid the grid the tetrad will be placed on
     */
    public Tetrad(MyBoundedGrid<Block> grid)
    {
        this.grid = grid;
        shape = (int)(Math.random()*7)+1;
        //int shape = 1;
        Location[] locs = new Location[4];
        if(shape == 1)
        {
            for(int i = 0; i < 4; i++)
            {
                blocks[i]=new Block();
                blocks[i].setColor(Color.RED);
            }
            locs[0] = new Location(2, 5);
            locs[1] = new Location(1, 5);
            locs[2] = new Location(0, 5);
            locs[3] = new Location(3, 5);
            addToLocations(grid, locs);
        }
        if(shape == 2)
        {
            for(int i = 0; i < 4; i++)
            {
                blocks[i]=new Block();
                blocks[i].setColor(Color.GRAY);
            }
            locs[0] = new Location(0, 4);
            locs[1] = new Location(0, 3);
            locs[2] = new Location(0, 5);
            locs[3] = new Location(1, 4);
            addToLocations(grid, locs);
        }
        if(shape == 3)
        {
            for(int i = 0; i < 4; i++)
            {
                blocks[i]=new Block();
                blocks[i].setColor(Color.CYAN);
            }
            locs[0] = new Location(0, 4);
            locs[1] = new Location(0, 5);
            locs[2] = new Location(1, 4);
            locs[3] = new Location(1, 5);
            addToLocations(grid, locs);
        }
        if(shape == 4)
        {
            for(int i = 0; i < 4; i++)
            {
                blocks[i]=new Block();
                blocks[i].setColor(Color.YELLOW);
            }
            locs[0] = new Location(1, 4);
            locs[1] = new Location(0, 4);
            locs[2] = new Location(2, 4);
            locs[3] = new Location(2, 5);
            addToLocations(grid, locs);
        }
        if(shape == 5)
        {
            for(int i = 0; i < 4; i++)
            {
                blocks[i]=new Block();
                blocks[i].setColor(Color.MAGENTA);
            }
            locs[0] = new Location(1, 4);
            locs[1] = new Location(0, 4);
            locs[2] = new Location(2, 4);
            locs[3] = new Location(2, 3);
            addToLocations(grid, locs);
        }
        if(shape == 6)
        {
            for(int i = 0; i < 4; i++)
            {
                blocks[i]=new Block();
                blocks[i].setColor(Color.BLUE);
            }
            locs[0] = new Location(0, 4);
            locs[1] = new Location(1, 4);
            locs[2] = new Location(1, 3);
            locs[3] = new Location(0, 5);
            addToLocations(grid, locs);
        }
        if(shape == 7)
        {
            for(int i = 0; i < 4; i++)
            {
                blocks[i]=new Block();
                blocks[i].setColor(Color.GREEN);
            }
            locs[0] = new Location(0, 4);
            locs[1] = new Location(1, 4);
            locs[2] = new Location(1, 5);
            locs[3] = new Location(0, 3);
            addToLocations(grid, locs);
        }
    }

    /**
     * Adds the blocks to the given locations in the given grid.
     * 
     * @param grid1 the grid to add the blocks to
     * @param locs the array of Location to add the blocks to
     */
    public void addToLocations(MyBoundedGrid<Block> grid1, Location[] locs)
    {
        for(int i = 0; i < blocks.length; i++)
        {
            blocks[i].putSelfInGrid(grid1, locs[i]);
        }
    }

    /**
     * Removes the tetrad blocks at the given locations.
     * 
     * @return the array of Locations removed
     */
    public Location[] removeBlocks()
    {
        Location[] locs = new Location[blocks.length];
        for (int i = 0; i < blocks.length; i++)
        {
            locs[i] = blocks[i].getLocation();
            blocks[i].removeSelfFromGrid();
        }
        return locs;
    }

    /**
     * Checks if all the locations are empty.
     * 
     * @param locs the locations being checked
     * @param grid1 the grid that the locations are in
     * @return true if all locs are empty; otherwise, 
     *         false.
     */
    private boolean areEmpty(MyBoundedGrid<Block> grid1, Location[] locs)
    {
        ArrayList<Location> occupiedLocs = grid1.getOccupiedLocations();
        boolean emptyAndValid = true;
        for (int i = 0; i < locs.length; i++)
        {
            if(!grid1.isValid(locs[i]))
                emptyAndValid = false;
            for(Location occupiedLoc: occupiedLocs)
            {
                if(occupiedLoc.equals(locs[i]))
                    emptyAndValid = false;
            }
        }
        return emptyAndValid;
    }

    /**
     * Moves a tetrad a certain amount of rows and cols if that position is valid
     * @param deltaRow the amount of rows down
     * @param deltaCol the amount of rows to the right
     * @return true if the translation is successful; otherwise,
     *         false
     */
    public boolean translate(int deltaRow, int deltaCol)
    {
        MyBoundedGrid<Block> grid1 = blocks[0].getGrid();
        Location[] oldLocs = removeBlocks();
        Location[] newLocs = new Location[blocks.length];
        for(int i = 0; i < newLocs.length; i++)
        {
            newLocs[i] = 
            new Location(oldLocs[i].getRow() + deltaRow, oldLocs[i].getCol() + deltaCol);
        }

        if(areEmpty(grid, newLocs))
        {
            addToLocations(grid1, newLocs);
            return true;
        }
        else
        {
            addToLocations(grid1, oldLocs);
            return false;
        }

    }
    /**
     * Rotates the block arount its pivot point.
     * @return true if the blocks can validly rotate
     * 
     */
    public boolean rotate()
    {
        if(shape == 3)
            return false;
        MyBoundedGrid<Block> grid1 = blocks[0].getGrid();
        Location[] oldLocs = removeBlocks();
        Location[] newLocs = new Location[blocks.length];
        newLocs[0] = new Location(oldLocs[0].getRow(), oldLocs[0].getCol());
        for(int i = 1; i < newLocs.length; i++)
        {
            newLocs[i] = 
            new Location(oldLocs[0].getRow() - oldLocs[0].getCol()+ oldLocs[i].getCol()
                         ,oldLocs[0].getRow() + oldLocs[0].getCol() -oldLocs[i].getRow());
        }
        if(areEmpty(grid1, newLocs))
        {
            addToLocations(grid1, newLocs);
            return true;
        }
        else
        {
            addToLocations(grid1, oldLocs);
            return false;
        }
    }
}