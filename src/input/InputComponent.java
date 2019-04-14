package input;

import java.util.Queue;

import physics.Direction;

/**
 * This interface models the IaInputComponent, that manages the Enemies' input.
 */
public interface InputComponent {

    /**
     * Creates a new Command.
     * @param direction : direction of the command.
     * @param distance : distance that will be covered by the entity.
     */
    void createCommand(Direction direction, double distance);

    /**
     * Gets the entity command queue.
     * @return command queue
     */
    Queue<Command> getCommandQueue();
}
