package utilities;

/**
 * Utility class that represents a position.
 */
public class Position {

    private int x;
    private int y;

    /**
     * Constructor for a new position.
     * @param x : coordinate x for position
     * @param y : coordinate y for position
     */
    public Position(final int x, final int y) {
        this.y = y;
        this.x = x;
    }

    /**
     * Getter for coordinate x.
     * @return coordinate x
     */
    public int getX() {
        return this.x;
    }

    /**
     * Setter for coordinate x.
     * @param x : new x coordinate to set
     */
    public void setX(final int x) {
        this.x = x;
    }

    /**
     * Getter for coordinate y.
     * @return coordinate y
     */
    public int getY() {
        return this.y;
    }

    /**
     * Setter for coordinate y.
     * @param y : new y coordinate to set
     */
    public void setY(final int y) {
        this.y = y;
    }

    /**
     * Check if two positions are equals.
     * @param p : position to compare
     * @return true if positions are equals, otherwise false
     */
    public boolean compareTo(final Position p) {
        return p.getX() == this.x && p.getY() == this.y;
    }
}
