package game.engine;

/**
 * This interface models the Game Loop, the game engine.
 *
 */
public interface GameEngine {

    /**
     * Starts the Game Loop.
     */
    void startLoop();

    /**
     * Stops the Game Loop.
     */
    void stopLoop();

    /**
     * Allows the loop to update the game.
     */
    void setUpdatable();

    /**
     * Forbids the loop to update the game.
     */
    void unsetUpdatable();
}
