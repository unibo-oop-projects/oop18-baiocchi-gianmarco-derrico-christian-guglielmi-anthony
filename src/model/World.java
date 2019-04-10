package model;

import java.awt.Canvas;
import java.util.Collection;
import java.util.Optional;
import java.util.Set;

import game.state.GameContext;
import game.theme.Theme;
import utilities.Graph;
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
     * Does the process input of any alive object.
     */
    void processInput();

    /**
     * Gets the current theme of the world.
     * @return the world's theme
     */
    Theme getTheme();

    /**
     * Gets the positions of free tiles.
     * @return free tiles' positions
     */
    Set<Position> getFreePosition();

    /**
     * Gets all objects that are in game.
     * @return all game object.
     */
    Set<? extends GameObject> getAllGameObjects();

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
    Player getPlayer();

    /**
     * Gets all bombs in game.
     * @return a queue of all bombs.
     */
    Collection<Bomb> getBombs();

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
     * Gets all flames that are in the world.
     * @return all flames
     */
    Collection<Flame> getFlames();

    /**
     * Gets the graph that has been built by the free positions.
     * @return free positions graph
     */
    Graph getFreePositionsGraph();

    /**
     * Gets the game context handler.
     * @return the game context handler.
     */
    GameContext getGameContext();

    /**
     * Adds a bomb in the world.
     * @param bomb : the bomb to add
     * @return if the bomb has been added or not
     */
    boolean addBomb(Bomb bomb);

    /**
     * Adds the flames in the world.
     * @param flames : the set of flames to add
     */
    void addFlames(Collection<Flame> flames);

    /**
     * Remove a game object from the world.
     * @param object : the object to remove
     * @param <X> : object's type to remove
     */
    <X extends GameObject> void removeObject(X object);
}
