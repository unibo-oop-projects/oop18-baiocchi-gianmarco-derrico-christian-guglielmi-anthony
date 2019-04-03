package model;

import input.Command;

/**
 *  Interface for moving objects.
 */
public interface DynamicObject extends AliveObject {

    /**
     * Process input entity.
     */
    void processInput();

    /**
     * Adds new input command to {@code DynamicObject}.
     * @param cmd : new command to be performed.
     */
    void addCommand(Command cmd);

    /**
     * Makes the entity move to an other {@link Position}.
     * @param elapsedTime : passed time between two frames.
     */
    void move(long elapsedTime);

}
