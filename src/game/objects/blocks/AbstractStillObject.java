package game.objects.blocks;

import java.awt.geom.Rectangle2D;

import game.object.AbstractGameObject;
import game.object.Solidity;
import game.physics.PhysicComponent;
import game.physics.PhysicComponentImpl;
import game.utilities.Position;

/**
 *  This class models a still {@link AbstractGameObject}.
 */
public abstract class AbstractStillObject extends AbstractGameObject {

    private final PhysicComponent physicComponent;

    /**
     * Creates an {@code AbstractStillObject}.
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
