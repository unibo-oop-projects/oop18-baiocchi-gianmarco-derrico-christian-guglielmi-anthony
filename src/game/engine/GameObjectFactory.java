package game.engine;

import model.BalloomEnemy;
import model.Block;
import model.Door;
import model.PickableObject;
import model.Player;

/**
 * This interface declares the method of a GameObjectFactory.
 */
public interface GameObjectFactory {

    /**
     * Create the player.
     * @return a new player
     */
    Player createPlayer();

    /**
     * Create a BalloomEnemy.
     * @return a new BalloomEnemy
     */
    BalloomEnemy createBalloomEnemy();

    /**
     * Create an unbreakable block.
     * @return a new unbreakable Block 
     */
    Block createUnbreakableBlock();

    /**
     * Create a breakable block.
     * @return a new breakable Block 
     */
    Block createBreakableBlock();

    /**
     * Create a door.
     * @return a new Door
     */
    Door createDoor();

    /**
     * Create a key.
     * @return a new Key
     */
    PickableObject createKey();
}
