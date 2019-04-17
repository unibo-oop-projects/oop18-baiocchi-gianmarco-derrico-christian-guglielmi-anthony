package game.maps;

import java.util.Random;

import game.world.GameObjectFactory;

/**
 * Class that builds a many {@link GameMap} layout and it returns one of them casually.
 */
public class MapGeneratorImpl implements MapGenerator {

    private final GameObjectFactory factory;
    private GameMap map;

    /**
     * Creates a {@code MapGeneratorImpl}.
     *
     * @param factory {@link GameObjectFactory} to build the unbreakable blocks
     */
    public MapGeneratorImpl(final GameObjectFactory factory) {
        this.factory = factory;
        this.initializeRandomMap();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public GameMap getMapType() {
        return this.map;
    }

    private void initializeRandomMap() {
        final int numMap = new Random().nextInt(3);
        if (numMap == 0) {
            this.map = new NormalMap(this.factory);
        } else if (numMap == 1) {
            this.map = new VerticalMap(this.factory);
        } else if (numMap == 2) {
            this.map = new HorizontalMap(this.factory);
        } else {
            this.map = new NormalMap(this.factory);
        }
    }

}
