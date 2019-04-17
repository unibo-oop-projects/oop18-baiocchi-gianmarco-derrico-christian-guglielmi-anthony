package game.maps;

import java.util.HashSet;
import java.util.Set;

import game.objects.blocks.Block;
import game.utilities.Position;

/**
 * Class to group the mutual elements of any {@link GameMap}.
 */
public abstract class AbstractGameMap implements GameMap {

    private final Set<Position> freePositions;
    private final Set<Block> layout;

    /**
     * Creates an {@code AbstractGameMap}.
     *
     * @param freePositions to initialize the {@link GameMap}
     */
    public AbstractGameMap(final Set<Position> freePositions) {
        this.layout = new HashSet<>();
        this.freePositions = freePositions;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Set<Block> getMapLayout() {
        return this.layout;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Set<Position> getFreePositions() {
        return this.freePositions;
    }

}
