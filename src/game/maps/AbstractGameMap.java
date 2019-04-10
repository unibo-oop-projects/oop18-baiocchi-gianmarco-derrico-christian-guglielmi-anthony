package game.maps;

import java.util.HashSet;
import java.util.Set;

import model.Block;

/**
 * Class to group the mutual elements of any game map.
 */
public abstract class AbstractGameMap implements GameMap {

    private final Set<Block> layout;

    /**
     * It initializes the still blocks layout.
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
