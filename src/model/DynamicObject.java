package model;

/**
 *  Interface for moving objects.
 */
public interface DynamicObject extends GameObject {

    /**
     *  Move method.
     */
    void move();

    /**
     * Updates entity state.
     * @param elapsedTime : passed time between two consecutive frames.
     */
    void update(long elapsedTime);

    /**
     * Process input entity.
     */
    void processInput();
}
