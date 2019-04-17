package game.graphics;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import game.utilities.FrameSizeUtils;

/**
 * Class that loads and stores a sprite sheet from a path.
 */
public class SpriteSheet {

    private static final int REAL_SPRITE_SIZE = 50;
    /**
     * It sets the sprite size used in game.
     */
    public static final int SPRITE_SIZE_IN_GAME = FrameSizeUtils.getEdgeLength() / FrameSizeUtils.NUM_TILES;

    private final BufferedImage sheet;

    /**
     * Creates {@code SpriteSheet}.
     *
     * @param path to load the sprite sheet
     * @throws IOException launched while loading
     */
    public SpriteSheet(final String path) throws IOException {
        this.sheet = ImageIO.read(getClass().getResource(path));
    }

    /**
     * Gets a single sprite taken from sheet.
     *
     * @param x coordinate to select the {@link Sprite}
     * @param y coordinate to select the {@link Sprite}
     * @return a buffered image of the {@link Sprite}
     */
    public BufferedImage getSingleSprite(final int x, final int y) {
        return this.sheet.getSubimage(x * REAL_SPRITE_SIZE - REAL_SPRITE_SIZE,
                                      y * REAL_SPRITE_SIZE - REAL_SPRITE_SIZE,
                                      REAL_SPRITE_SIZE, REAL_SPRITE_SIZE);
    }

    /**
     * Gets the sprite size to draw it.
     *
     * @return the {@link Sprite} size used in game
     */
    public int getSpriteSize() {
        return SPRITE_SIZE_IN_GAME;
    }
}
