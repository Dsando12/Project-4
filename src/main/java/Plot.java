/*
* Class: CMSC203
* Instructor: Gary Thai
* Description: In the window it is the calulation of the plot of land and checks if it overlaps
* Due: 11/03/2025
 * Platform/compiler: IntelliJ IDEA CE
 * I pledge that I have completed the programming
assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
* Print your Name here: David Sandoval
*/

/**
 * This class begins with the creation of the plot calculations
 */

public class Plot {
    private int x, y, width, depth;


    public Plot() {
        this(0, 0, 1, 1);
    }

    /**
     *  the varbiles are named
     * @param x X coordinate
     * @param y Y coordinate
     * @param width Width of the plot
     * @param depth Depth of the plot
     */

    public Plot(int x, int y, int width, int depth) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.depth = depth;
    }

    /**
     * the constructor
     *
     * @param other another example of the constructor
     */

    public Plot(Plot other) {
        this(other.x, other.y, other.width, other.depth);
    }


    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getDepth() { return depth; }

    /**
     * see if there is any overlaps
     *
     * @param other checking of the other plot
     * @return to the plot if it isn't overlaped
     */

    public boolean overlaps(Plot other) {
        if (other == null) return false;
        return !(x + width <= other.x || other.x + other.width <= x ||
                y + depth <= other.y || other.y + other.depth <= y);
    }

    /**
     * checks if the plot overlaps any other plot
     *
     * @param other checks if the other plot is overlapped
     * @return returns if it isn't overlapped
     */

    public boolean encompasses(Plot other) {
        if (other == null) return false;
        return x <= other.x &&
                y <= other.y &&
                (x + width) >= (other.x + other.width) &&
                (y + depth) >= (other.y + other.depth);
    }

    @Override
    public String toString() {
        return x + "," + y + "," + width + "," + depth;
    }
}


