package game.maps;

import java.util.Set;

import model.Block;

/**
 * Interface to models any still blocks layout in the game map.
 */
public interface GameMap {

    /**
     * Gets the block map layout.
     * @return map still blocks layout generated casually between three types.
     */
    Set<Block> getMapLayout();
}
