package game.theme;

import java.util.ArrayList;
import java.util.List;

import graphics.Sprite;

/**
 * Class that manages enemies and player sprites.
 */
public abstract class AbstractEntitySprites {

    private final List<Sprite> stop = new ArrayList<>();
    private final List<Sprite> left = new ArrayList<>();
    private final List<Sprite> right = new ArrayList<>();
    private final List<Sprite> down = new ArrayList<>();
    private final List<Sprite> up = new ArrayList<>();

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
