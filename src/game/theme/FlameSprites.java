package game.theme;

import graphics.Sprite;
import graphics.SpriteSheet;

/**
 * It stores any flame sprite.
 */
public class FlameSprites extends AbstractFlameBombSprites {

    private static final int Y_LOCATION = 12;
    private static final int N_SPRITES = 7;

    /**
     * Constructor that initialize door sprites.
     * @param sheet : png sheet where to tale the sprites
     */
    public FlameSprites(final SpriteSheet sheet) {
        super();
        for (int i = 0; i < N_SPRITES; i++) {
            super.getSprites().add(new Sprite(sheet, i + 1, Y_LOCATION));
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getNumMaxSprites() {
        return N_SPRITES;
    }
}
