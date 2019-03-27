package physics;

import java.awt.geom.Rectangle2D;
import java.util.Set;

import graphics.SpriteSheet;
import model.AbstractStillObject;
import model.GameObject;

/**
 * Class to manage any entity physics.
 */
public abstract class AbstractPhysicsComponent {

    private final GameObject entity;

    /**
     * Constructor.
     * @param entity : to manage its physics
     */
    public AbstractPhysicsComponent(final GameObject entity) {
        this.entity = entity;
    }

    /**
     * Check a generic collision with this entity.
     * @param tile : object which to check the collision
     * @return true/false if this entity collide with the tile passed
     */
    public boolean checkGenericCollision(final GameObject tile) {
        return tile.getBounds().intersects(this.entity.getBounds());
    }

    /**
     * Get the entity shape in game.
     * @return the entity shape
     */
    public Rectangle2D getBounds() {
        return new Rectangle2D.Double(this.entity.getPosition().getX(), this.entity.getPosition().getY(),
                                      SpriteSheet.SPRITE_SIZE_IN_GAME, SpriteSheet.SPRITE_SIZE_IN_GAME);
    }

    /**
     * Entity getter.
     * @return the entire entity
     */
    public GameObject getEntity() {
        return this.entity;
    }

    /**
     * Method to check any wall collision.
     * @param walls : walls on which to check the collision
     */
    public abstract void checkWallsCollisions(Set<AbstractStillObject> walls);
}
