package game.maps;

import java.util.Set;
import java.util.stream.Collectors;

import game.engine.GameObjectFactory;
import graphics.SpriteSheet;
import utilities.Position;

/**
 * It represents a normal map.
 */
public class NormalMap extends AbstractGameMap {

    private static final int SPRITE_SIZE = SpriteSheet.SPRITE_SIZE_IN_GAME;

    /**
     * Builds a normal map composed by blocks with same distance between them.
     * @param freePositions to place the blocks
     * @param factory to create blocks
     */
    public NormalMap(final Set<Position> freePositions, final GameObjectFactory factory) {
        super();
        this.getMapLayout().addAll(freePositions.stream()
                                                .filter(p -> (p.getX() / SPRITE_SIZE) % 2 == 0
                                                              && (p.getY() / SPRITE_SIZE) % 2 == 0)
                                                .map(a -> factory.createUnbreakableBlock(a))
                                                .collect(Collectors.toSet()));
    }
}
