package graphics;

import java.awt.image.BufferedImage;

/**
 * Class that represents a single sprite.
 */
public class Sprite {

    private final BufferedImage image;

    /**
     * Constructor.
     * @param sheet : where to take the single sprite
     * @param x : coordinate to select the sprite
     * @param y : coordinate to select the sprite
     */
    public Sprite(final SpriteSheet sheet, final int x, final int y) {
        this.image = sheet.getSingleSprite(x, y);
    }

    /**
     * Getter for the sprite buffered image.
     * @return a buffered image of the sprite
     */
    public BufferedImage getBufferedImage() {
        return this.image;
    }
}
