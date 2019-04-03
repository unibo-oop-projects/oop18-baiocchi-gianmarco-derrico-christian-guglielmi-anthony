package game.theme;

import graphics.Sprite;
import graphics.SpriteSheet;

/**
 * It stores any bomb sprite.
 */
public class BombSprites extends AbstractFlameBombSprites {

    private static final int Y_LOCATION = 2;
    private static final int STARTING_X_LOCATION = 3;
    private static final int N_SPRITES = 4;

    /**
     * Constructor that initialize door sprites.
     * @param sheet : png sheet where to tale the sprites
     */
    public BombSprites(final SpriteSheet sheet) {
        super();
        for (int i = 0; i < N_SPRITES; i++) {
            super.getSprites().add(new Sprite(sheet, i + STARTING_X_LOCATION, Y_LOCATION));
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
