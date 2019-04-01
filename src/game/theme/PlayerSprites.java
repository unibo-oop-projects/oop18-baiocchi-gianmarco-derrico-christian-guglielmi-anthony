package game.theme;

import graphics.Sprite;
import graphics.SpriteSheet;

/**
 * Class that stores any player sprite.
 */
public class PlayerSprites extends AbstractEntitySprites {

    private static final int SPRITES_TO_MOVE = 7;
    private static final int SPRITES_TO_STAY = 2;
    private static final int Y_LOCATION_STOP = 2;
    private static final int Y_LOCATION_MOVE_LEFT = 3;
    private static final int Y_LOCATION_MOVE_RIGHT = 4;
    private static final int Y_LOCATION_MOVE_UP = 5;
    private static final int Y_LOCATION_MOVE_DOWN = 6;

    /**
     * Constructor for any sprites initialization.
     * @param sheet : png sheet where to take any sprite
     */
    public PlayerSprites(final SpriteSheet sheet) {
        super();
        for (int i = 0; i < SPRITES_TO_STAY; i++) {
            super.getStopSprites().add(new Sprite(sheet, i + 1, Y_LOCATION_STOP));
        }
        for (int i = 0; i < SPRITES_TO_MOVE; i++) {
            super.getRightSprites().add(new Sprite(sheet, i + 1, Y_LOCATION_MOVE_RIGHT));
            super.getLeftSprites().add(new Sprite(sheet, i + 1, Y_LOCATION_MOVE_LEFT));
            super.getDownSprites().add(new Sprite(sheet, i + 1, Y_LOCATION_MOVE_DOWN));
            super.getUpSprites().add(new Sprite(sheet, i + 1, Y_LOCATION_MOVE_UP));
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getMaxSizeSprites() {
        return this.getLeftSprites().size();
    }
}
