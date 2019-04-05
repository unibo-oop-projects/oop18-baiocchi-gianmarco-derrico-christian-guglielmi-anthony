package model;

import java.awt.Canvas;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.BlockingQueue;

import utilities.Position;

/**
 * 
 */
public interface World {

    /**
     * This method updates world's state.
     * @param elapseTime : passed time between two frames
     */
    void update(long elapseTime);

    /**
     * Render all objects' sprites.
     */
    void render();

    /**
     * Gets the positions of free tiles.
     * @return free tiles' positions
     */
    Set<Position> getFreePosition();

    /**
     * Gets all objects that are in game.
     * @return all game object.
     */
    Set<GameObject> getAllGameObjects();

    /**
     * Gets all blocks.
     * @return a set of all blocks
     */
    Set<Block> getBlocks();

    /**
     * Gets all the enemies in game.
     * @return a set of all enemies.
     */
    Set<DynamicObject> getEnemies();

    /**
     * Gets the player.
     * @return the player
     */
    DynamicObject getPlayer();

    /**
     * Gets all bombs in game.
     * @return a queue of all bombs.
     */
    BlockingQueue<Bomb> getBombs();

    /**
     * Gets the door.
     * @return the door
     */
    Door getDoor();

    /**
     * Gets the key.
     * @return the key
     */
    Optional<PickableObject> getKey();

    /**
     * Gets the world's canvas.
     * @return the canvas of the world
     */
    Canvas getCanvas();

    /**
     * Remove a game object from the world.
     * @param object : the object to remove
     */
    void removeObject(GameObject object);
}
