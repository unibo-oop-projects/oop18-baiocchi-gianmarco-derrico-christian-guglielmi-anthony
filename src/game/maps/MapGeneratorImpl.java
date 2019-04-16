package game.maps;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import game.graphics.SpriteSheet;
import game.objects.blocks.Block;
import game.utilities.FrameSizeUtils;
import game.utilities.Position;
import game.world.GameObjectFactory;

/**
 * Class that builds a many {@link GameMap} layout and it returns one of them casually.
 */
public class MapGeneratorImpl implements MapGenerator {

    private static final int LOWER_BOUND = 1;
    private static final int NUM_TILES = FrameSizeUtils.NUM_TILES;
    private static final int SPRITE_SIZE = SpriteSheet.SPRITE_SIZE_IN_GAME;

    private final Set<Position> freePositions;
    private final GameObjectFactory factory;
    private GameMap map;

    /**
     * Creates a {@code MapGeneratorImpl}.
     *
     * @param factory {@link GameObjectFactory} to build the unbreakable blocks
     */
    public MapGeneratorImpl(final GameObjectFactory factory) {
        this.freePositions = new HashSet<>();
        this.factory = factory;
        this.initializeFreePositions();
        this.initializeRandomMap();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Set<Block> getRandomUnbreakableBlocksLayout() {
        return this.map.getMapLayout();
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

    private void initializeRandomMap() {
        final int numMap = new Random().nextInt(3);
        if (numMap == 0) {
            this.map = new NormalMap(this.freePositions, this.factory);
        } else if (numMap == 1) {
            this.map = new VerticalMap(this.freePositions, this.factory);
        } else if (numMap == 2) {
            this.map = new HorizontalMap(this.freePositions, this.factory);
        } else {
            this.map = new NormalMap(this.freePositions, this.factory);
        }
    }

}
