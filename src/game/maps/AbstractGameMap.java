package game.maps;

import java.util.HashSet;
import java.util.Set;

import game.objects.blocks.Block;

/**
 * Class to group the mutual elements of any {@link GameMap}.
 */
public abstract class AbstractGameMap implements GameMap {

    private final Set<Block> layout;

    /**
     * Creates an {@code AbstractGameMap}.
     */
    public AbstractGameMap() {
        this.layout = new HashSet<>();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Set<Block> getMapLayout() {
        return this.layout;
    }

}
