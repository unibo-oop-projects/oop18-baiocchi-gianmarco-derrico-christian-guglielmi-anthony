package game.maps;

import java.util.Set;

import model.Block;
import utilities.Position;

/**
 * Class that represents a game map supplied casually.
 */
public interface MapGenerator {

    /**
     * Gets free positions on the game map.
     * @return free positions
     */
    Set<Position> getFreePositions();

    /**
     * Gets blocks supplied casually (between three choices).
     * @return unbreakable block to build a game map
     */
    Set<Block> getRandomUnbreakableBlocksLayout();
}
