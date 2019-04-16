package game.physics;

import java.util.Set;

import game.object.GameObject;

/**
 * Class to manage any entity physics.
 */
public abstract class AbstractPhysicsComponent extends PhysicComponentImpl implements CollisionPhysics {

    /**
     * Constructor.
     * @param entity : to manage its physics
     */
    public AbstractPhysicsComponent(final GameObject entity) {
        super(entity);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean checkGenericCollision(final GameObject tile) {
        return tile.getBounds().intersects(super.getObject().getBounds());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public abstract void checksCollisions(Set<? extends GameObject> objects);
}
