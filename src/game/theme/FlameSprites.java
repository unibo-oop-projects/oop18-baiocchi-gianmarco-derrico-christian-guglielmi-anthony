package game.theme;

import java.util.stream.Collectors;
import java.util.stream.IntStream;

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
        IntStream.range(0, N_SPRITES).mapToObj(a -> new Sprite(sheet, a + 1, Y_LOCATION))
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
