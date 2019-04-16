package game.physics;

import java.util.Set;

import game.object.GameObject;

/**
 * Interface to check any collision.
 */
public interface CollisionPhysics {

    /**
     * Check a generic collision with this entity.
     * @param tile : object which to check the collision
     * @return true/false if this entity collide with the tile passed
     */
    boolean checkGenericCollision(GameObject tile);

    /**
     * Method to check any collision.
     * @param objects : objects entity can collide with.
     */
    void checksCollisions(Set<? extends GameObject> objects);

}
