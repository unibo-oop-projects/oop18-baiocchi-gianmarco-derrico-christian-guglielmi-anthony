package graphics;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import utilities.Position;

/**
 * Class that loads a sprite sheet from path.
 */
public class SpriteSheet {

    private static final int REAL_SPRITE_SIZE = 50;
    private static final int SPRITE_SIZE_IN_GAME = 0; //to calculate

    private final BufferedImage sheet;

    /**
     * Constructor.
     * @param path : sprite sheet location
     * @throws IOException : while loading
     */
    public SpriteSheet(final String path) throws IOException {
        this.sheet = ImageIO.read(getClass().getResource(path));
    }

    /**
     * Get a single sprite from sheet.
     * @param p : it indicates which sprite to take from sheet
     * @return a buffered image of the sprite
     */
    public BufferedImage getSingleSprite(final Position p) {
        return this.sheet.getSubimage(p.getX(), p.getY(), REAL_SPRITE_SIZE, REAL_SPRITE_SIZE);
    }

    /**
     * Getter for sprite size to draw.
     * @return the sprite size to use in game
     */
    public int getSpriteSize() {
        return SPRITE_SIZE_IN_GAME;
    }
}
