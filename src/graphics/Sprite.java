package graphics;

import java.awt.image.BufferedImage;

import utilities.Position;

/**
 * Class that represents a single sprite.
 */
public class Sprite {

    private final BufferedImage image;

    /**
     * Constructor.
     * @param sheet : where to take the single sprite
     * @param p : to select the sprite
     */
    public Sprite(final SpriteSheet sheet, final Position p) {
        this.image = sheet.getSingleSprite(p);
    }

    /**
     * Getter for the sprite buffered image.
     * @return a buffered image of the sprite
     */
    public BufferedImage getBufferedImage() {
        return this.image;
    }
}
