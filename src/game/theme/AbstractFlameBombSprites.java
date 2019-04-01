package game.theme;

import java.util.ArrayList;
import java.util.List;

import graphics.Sprite;

/**
 * Class to store any sprites about bomb or flame.
 */
public abstract class AbstractFlameBombSprites {

    private final List<Sprite> sprites;

    /**
     * Constructor that initializes sprites list.
     */
    public AbstractFlameBombSprites() {
        this.sprites = new ArrayList<>();
    }

    /**
     * @return list of sprites
     */
    public List<Sprite> getSprites() {
        return this.sprites;
    }

    /**
     * @return the max size of any list of sprites
     */
    public abstract int getNumMaxSprites();
}
