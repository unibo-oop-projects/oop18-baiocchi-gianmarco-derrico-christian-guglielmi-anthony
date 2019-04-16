package game.input;

import game.physics.Direction;

/**
 * This interface models a generic InputComponent for .
 */
public interface InputComponent {

    /**
     * Creates a new Command.
     *
     * @param direction of the command
     * @param distance covered by the entity in a second
     */
    void createCommand(Direction direction, double distance);

    /**
     * Process input entity.
     */
    void processInput();

}
