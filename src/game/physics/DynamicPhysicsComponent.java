package game.physics;

import java.awt.geom.Rectangle2D;

import game.utilities.VelocityImpl;

/**
 * Interface to models the physics for entities in movement.
 */
public interface DynamicPhysicsComponent extends CollisionPhysics, PhysicComponent {

    /**
     * Moves the DynamicObject.
     * @param elapsedTime : time between two frames
     */
    void move(long elapsedTime);

    /**
     * Gets an entity shape.
     * @return a rectangle to check a upper bound collision
     */
    Rectangle2D getTopBound();

    /**
     * Gets an entity shape.
     * @return a rectangle to check a lower bound collision
     */
    Rectangle2D getLowerBound();

    /**
     * Gets an entity shape.
     * @return a rectangle to check a left bound collision
     */
    Rectangle2D getLeftBound();

    /**
     * Gets an entity shape.
     * @return a rectangle to check a right bound collision
     */
    Rectangle2D getRightBound();

    /**
     * Gets the dynamic object's {@link VelocityImpl}.
     * @return the dynamic object velocity
     */
    VelocityImpl getVelocity();

    /**
     * Checks collisions with bombs.
     */
    void checkBombCollisions();

}
