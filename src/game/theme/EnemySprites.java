package game.theme;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

import graphics.Sprite;
import graphics.SpriteSheet;

/**
 * Class that stores any enemy sprite.
 */
public class EnemySprites extends AbstractEntitySprites {

    private static final int SPRITES_TO_MOVE = 4;
    private static final int SPRITES_TO_STAY = 2;
    private static final int Y_LOCATION_MOVE_LEFT = 0;
    private static final int Y_LOCATION_MOVE_RIGHT = 1;
    private static final int Y_LOCATION_MOVE_UP = 2;
    private static final int Y_LOCATION_MOVE_DOWN = 3;
    private static final int Y_LOCATION_STOP = 4;

    /**
     * Constructor for any sprites initialization.
     * @param sheet of sprites where to take any sprite
     * @param coordinateY that indicates the starting Y position in spritesheet to take sprites enemy
     */
    public EnemySprites(final SpriteSheet sheet, final int coordinateY) {
        super();
        IntStream.range(0, SPRITES_TO_STAY).mapToObj(a -> new Sprite(sheet, a + 1, Y_LOCATION_STOP + coordinateY))
                                           .collect(Collectors.toList())
                                           .forEach(a -> super.getStopSprites().add(a));
        for (int i = 0; i < SPRITES_TO_MOVE; i++) {
            super.getRightSprites().add(new Sprite(sheet, i + 1, Y_LOCATION_MOVE_RIGHT + coordinateY));
            super.getLeftSprites().add(new Sprite(sheet, i + 1, Y_LOCATION_MOVE_LEFT + coordinateY));
            super.getDownSprites().add(new Sprite(sheet, i + 1, Y_LOCATION_MOVE_DOWN + coordinateY));
            super.getUpSprites().add(new Sprite(sheet, i + 1, Y_LOCATION_MOVE_UP + coordinateY));
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getMaxSizeSprites() {
        return SPRITES_TO_MOVE;
    }
}
