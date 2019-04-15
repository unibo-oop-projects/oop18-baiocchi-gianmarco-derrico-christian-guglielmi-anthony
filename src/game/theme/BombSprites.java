package game.theme;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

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
        IntStream.range(0, N_SPRITES).mapToObj(a -> new Sprite(sheet, a + STARTING_X_LOCATION, Y_LOCATION))
                                     .collect(Collectors.toList())
                                     .forEach(a -> super.getSprites().add(a));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getNumMaxSprites() {
        return N_SPRITES;
    }
}
