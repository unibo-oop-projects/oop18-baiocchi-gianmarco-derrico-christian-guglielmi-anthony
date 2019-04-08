package game.maps;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import game.engine.GameObjectFactory;
import graphics.SpriteSheet;
import model.Block;
import utilities.FrameSizeUtils;
import utilities.Position;

/**
 * Class that builds three types of unbreakable blocks layout
 * and it returns one of them casually.
 */
public class GameRandomMapImpl implements GameMap {

    private static final int LOWER_BOUND = 1;
    private static final int NUM_TILES = FrameSizeUtils.NUM_TILES;
    private static final int SPRITE_SIZE = SpriteSheet.SPRITE_SIZE_IN_GAME;

    private final Set<Position> freePositions;
    private final GameObjectFactory factory;

    /**
     * Builds a game map starting from free tiles and unbreakable blocks.
     * @param factory to build the unbreakable blocks
     */
    public GameRandomMapImpl(final GameObjectFactory factory) {
        this.freePositions = new HashSet<>();
        this.factory = factory;
        this.initializeFreePositions();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Set<Block> getRandomUnbreakableBlocksLayout() {
        final Random randomNumber = new Random();
        switch (randomNumber.nextInt(3)) {
        case 0:
            return this.normalMap();
        case 1:
            return this.verticalMap();
        case 2:
            return this.horizontalMap();
        default:
            return this.normalMap();
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Set<Position> getFreePositions() {
        return this.freePositions;
    }

    private void initializeFreePositions() {
        IntStream.range(LOWER_BOUND, NUM_TILES - 1)
                 .mapToObj(x -> IntStream.range(LOWER_BOUND, NUM_TILES - 1)
                 .mapToObj(y -> new Position(y * SPRITE_SIZE, x * SPRITE_SIZE))
                 .collect(Collectors.toSet()))
                 .forEach(s -> this.freePositions.addAll(s));
    }

    private Set<Block> normalMap() {
        return this.freePositions.stream().filter(p -> (p.getX() / SPRITE_SIZE) % 2 == 0
                                                        && (p.getY() / SPRITE_SIZE) % 2 == 0)
                                          .map(a -> this.factory.createUnbreakableBlock(a))
                                          .collect(Collectors.toSet());
    }

    private Set<Block> verticalMap() {
        return this.freePositions.stream()
                                 .filter(p -> (p.getX() / SPRITE_SIZE) >= 2
                                               && (p.getX() / SPRITE_SIZE) < NUM_TILES - 2
                                               && (p.getY() / SPRITE_SIZE) % 2 == 0)
                                 .map(a -> this.factory.createUnbreakableBlock(a))
                                 .collect(Collectors.toSet());
    }

    private Set<Block> horizontalMap() {
        return this.freePositions.stream()
                                 .filter(p -> (p.getY() / SPRITE_SIZE) >= 2
                                               && (p.getY() / SPRITE_SIZE) < NUM_TILES - 2
                                               && (p.getX() / SPRITE_SIZE) % 2 == 0)
                                 .map(a -> this.factory.createUnbreakableBlock(a))
                                 .collect(Collectors.toSet());
    }
}
