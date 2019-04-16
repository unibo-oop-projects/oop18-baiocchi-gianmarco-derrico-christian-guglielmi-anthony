package physics;

import java.awt.geom.Rectangle2D;

import model.GameObject;

/**
 * This interface declares the methods of the physic of all game objects.
 */
public interface PhysicComponent {

    /**
     * Gets the entity shape in game.
     * 
     * @return the entity shape
     */
    Rectangle2D getBounds();

    /**
     * Gets the object.
     * 
     * @return the entire object
     */
    GameObject getObject();

}
