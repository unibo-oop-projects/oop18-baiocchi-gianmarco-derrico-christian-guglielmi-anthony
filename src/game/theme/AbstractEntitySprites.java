package game.theme;

import java.util.ArrayList;
import java.util.List;

import graphics.Sprite;

/**
 * Class that manages enemies and player sprites.
 */
public abstract class AbstractEntitySprites {

    private final List<Sprite> stop;
    private final List<Sprite> left;
    private final List<Sprite> right;
    private final List<Sprite> down;
    private final List<Sprite> up;

    /**
     * Constructor that initializes all sprites lists for any movement.
     */
    public AbstractEntitySprites() {
        this.stop = new ArrayList<>();
        this.left = new ArrayList<>();
        this.right = new ArrayList<>();
        this.up = new ArrayList<>();
        this.down = new ArrayList<>();
    }

    /**
     * @return list of sprites to represent a still entity
     */
    public List<Sprite> getStopSprites() {
        return this.stop;
    }

    /**
     * @return list of sprites to represent an entity that goes left
     */
    public List<Sprite> getLeftSprites() {
        return this.left;
    }

    /**
     * @return list of sprites to represent an entity that goes right
     */
    public List<Sprite> getRightSprites() {
        return this.right;
    }

    /**
     * @return list of sprites to represent an entity that goes down
     */
    public List<Sprite> getDownSprites() {
        return this.down;
    }

    /**
     * @return list of sprites to represent an entity that goes up
     */
    public List<Sprite> getUpSprites() {
        return this.up;
    }

    /**
     * @return the max size of any list of sprites
     */
    public abstract int getMaxSizeSprites();
}
