package game.utilities;

import java.util.Optional;

import game.graphics.SpriteSheet;

/**
 * Utility class that represents a position in game.
 */
public class Position {

    private double x;
    private double y;

    /**
     * Creates a new {@code Position}.
     *
     * @param x coordinate
     * @param y coordinate
     */
    public Position(final double x, final double y) {
        this.y = y;
        this.x = x;
    }

    /**
     * Create a new {@code Position}.
     *
     * @param p is the new position
     */
    public Position(final Position p) {
        this.x = p.getX();
        this.y = p.getY();
    }

    /**
     * Gets coordinate x.
     *
     * @return coordinate x
     */
    public double getX() {
        return this.x;
    }

    /**
     * Sets coordinate x.
     *
     * @param x value to set
     */
    public void setX(final double x) {
        this.x = x;
    }

    /**
     * Gets coordinate y.
     *
     * @return coordinate y
     */
    public double getY() {
        return this.y;
    }

    /**
     * Sets coordinate y.
     *
     * @param y value to set
     */
    public void setY(final double y) {
        this.y = y;
    }

    /*
     * @see java.lang.Object#hashCode()
     */
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        long temp;
        temp = Double.doubleToLongBits(x);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        temp = Double.doubleToLongBits(y);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        return result;
    }

    /*
     * @see java.lang.Object#equals()
     */
    @Override
    public boolean equals(final Object obj) {
        Optional<Position> other = Optional.empty();
        final int sprDim = SpriteSheet.SPRITE_SIZE_IN_GAME;
        if (obj != null && this.getClass().equals(obj.getClass())) {
            other = Optional.of((Position) obj);
        }
        return (other.isPresent()) ? Math.round(this.getX() / sprDim) == Math.round(other.get().getX() / sprDim)
                && Math.round(this.getY() / sprDim) == Math.round(other.get().getY() / sprDim) : false;
    }

    /*
     * @see java.lang.Object#toString()
     */
    @Override
    public String toString() {
        return "X(" + Math.round(this.x / SpriteSheet.SPRITE_SIZE_IN_GAME)
           + "),Y(" + Math.round(this.y / SpriteSheet.SPRITE_SIZE_IN_GAME) + ")";
    }

    /**
     * Controls if a {@code Position} is equals to the center of a tile.
     *
     * @return a boolean that indicates if position is the center of a tile.
     */
    public boolean isCentered() {
        return Math.round(this.x) % (SpriteSheet.SPRITE_SIZE_IN_GAME) == 0
               && Math.round(this.y) % (SpriteSheet.SPRITE_SIZE_IN_GAME) == 0;
    }

    /**
     * Set position correctly inside game tile. This function sets properly the
     * taken position from the input related to the minimum distance between two
     * game tile.
     *
     * @param position to be centered
     * @return a new centered position
     */
    public Position setInTile(final Position position) {
        final double dimSprite = SpriteSheet.SPRITE_SIZE_IN_GAME;
        return new Position(Math.round(position.getX() / dimSprite) * dimSprite,
                Math.round(position.getY() / dimSprite) * dimSprite);
    }

}
