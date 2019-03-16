package model;

/**
 *  Interface for moving objects.
 */
public interface DynamicObject extends AliveObject {

    /**
     *  Move method.
     */
    void move();

    /**
     * Process input entity.
     */
    void processInput();
}
