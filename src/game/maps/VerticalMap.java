package game.maps;

import java.util.Set;
import java.util.stream.Collectors;

import game.engine.GameObjectFactory;
import graphics.SpriteSheet;
import utilities.FrameSizeUtils;
import utilities.Position;

/**
 * It represents a map where blocks are placed vertically.
 */
public class VerticalMap extends AbstractGameMap {

    private static final int SPRITE_SIZE = SpriteSheet.SPRITE_SIZE_IN_GAME;
    private static final int NUM_TILES = FrameSizeUtils.NUM_TILES;

    /**
     * Builds a map composed by blocks with same distance between them and
     * disposed vertically.
     * @param freePositions to place the blocks
     * @param factory to create blocks
     */
    public VerticalMap(final Set<Position> freePositions, final GameObjectFactory factory) {
        super();
        this.getMapLayout().addAll(freePositions.stream()
                                                .filter(p -> (p.getX() / SPRITE_SIZE) >= 2
                                                              && (p.getX() / SPRITE_SIZE) < NUM_TILES - 2
                                                              && (p.getY() / SPRITE_SIZE) % 2 == 0)
                                                .map(a -> factory.createUnbreakableBlock(a))
                                                .collect(Collectors.toSet()));
    }
}
