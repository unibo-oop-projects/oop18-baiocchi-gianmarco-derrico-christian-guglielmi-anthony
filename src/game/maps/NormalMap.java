package game.maps;

import java.util.Set;
import java.util.stream.Collectors;

import game.graphics.SpriteSheet;
import game.utilities.Position;
import game.world.GameObjectFactory;

/**
 * It represents a normal {@link GameMap} layout where blocks are evenly distributed.
 */
public class NormalMap extends AbstractGameMap {

    private static final int SPRITE_SIZE = SpriteSheet.SPRITE_SIZE_IN_GAME;
    private static final int EVEN_INDEX = 2;

    /**
     * Creates a {@code NormalMap} composed by blocks with same distance between them.
     *
     * @param freePositions to place the blocks
     * @param factory {@link GameObjectFactory} to create blocks
     */
    public NormalMap(final Set<Position> freePositions, final GameObjectFactory factory) {
        super(freePositions);
        this.getMapLayout().addAll(freePositions.stream()
                                                .filter(p -> (p.getX() / SPRITE_SIZE) % EVEN_INDEX == 0
                                                              && (p.getY() / SPRITE_SIZE) % EVEN_INDEX == 0)
                                                .map(a -> factory.createUnbreakableBlock(a))
                                                .collect(Collectors.toSet()));
    }

}
