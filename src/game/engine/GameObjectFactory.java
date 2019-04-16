package game.engine;

import model.BalloomEnemy;
import model.Block;
import model.Door;
import model.GhostEnemy;
import model.PickableObject;
import model.Player;
import model.SmartEnemy;
import model.World;
import utilities.Position;

/**
 * This interface declares the method of a GameObjectFactory.
 */
public interface GameObjectFactory {

    /**
     * Creates the player.
     * 
     * @param position player's position.
     * @param world the world where to add the player
     * @return a new player
     */
    Player createPlayer(Position position, World world);

    /**
     * Creates a BalloomEnemy.
     * 
     * @param position enemy's position
     * @param world the world where to add the balloom enemy
     * @return a new BalloomEnemy
     */
    BalloomEnemy createBalloomEnemy(Position position, World world);

    /**
     * Creates a GhostEnemy.
     * 
     * @param position enemy's position
     * @param world the world where to add the ghost enemy
     * @return a new GhostEnemy
     */
    GhostEnemy createGhostEnemy(Position position, World world);

    /**
     * Creates a SmartEnemy.
     * 
     * @param position enemy's position
     * @param world the world where to add the smart enemy
     * @return a new SmartEnemy
     */
    SmartEnemy createSmartEnemy(Position position, World world);

    /**
     * Creates an unbreakable block.
     * 
     * @param position block's position
     * @return a new unbreakable Block
     */
    Block createUnbreakableBlock(Position position);

    /**
     * Creates a breakable block.
     * 
     * @param position block's position
     * @return a new breakable Block
     */
    Block createBreakableBlock(Position position);

    /**
     * Creates a door.
     * 
     * @param position door's position
     * @return a new Door
     */
    Door createDoor(Position position);

    /**
     * Creates a key.
     * 
     * @param position key's position
     * @return a new Key
     */
    PickableObject createKey(Position position);
}
