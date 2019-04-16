package game.maps;

import java.util.Set;

import game.objects.blocks.Block;
import game.utilities.Position;

/**
 * Class that represents a game map supplied casually.
 */
public interface MapGenerator {

    /**
     * Gets free positions.
     *
     * @return free {@link Position} in the map
     */
    Set<Position> getFreePositions();

    /**
     * Gets a set of unbreakable blocks.
     *
     * @return a map still {@link block} layout generated casually
     */
    Set<Block> getRandomUnbreakableBlocksLayout();

}
