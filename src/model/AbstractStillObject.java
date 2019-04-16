package model;

import java.awt.geom.Rectangle2D;

import physics.PhysicComponent;
import physics.PhysicComponentImpl;
import utilities.Position;

/**
 *  This class models a still {@link AbstractGameObject}.
 */
public abstract class AbstractStillObject extends AbstractGameObject {

    private final PhysicComponent physicComponent;

    /**
     * Creates a still object.
     * 
     * @param breakable the possibility to break the object
     * @param position object's position
     */
    public AbstractStillObject(final Solidity breakable, final Position position) {
        super(breakable, position);
        this.physicComponent = new PhysicComponentImpl(this);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Rectangle2D getBounds() {
        return this.physicComponent.getBounds();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Position getPosition() {
        return new Position(super.getPosition());
    }
}
