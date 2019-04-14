package model;

import java.awt.geom.Rectangle2D;

import physics.Direction;
import utilities.Position;

/**
 * This class is an abstract implementation of {@link DynamicObject}.
 * It defines a generic dynamic game entity.
 */
public abstract class AbstractEntity extends AbstractGameObject implements DynamicObject {

    private Direction direction;
    private double spaceX;
    private double spaceY;
    private final World world;

    /**
     * Creates AbstractEntity.
     * @param position : initial entity position.
     * @param solid : a boolean value that says if entity is solid or not.
     * @param breakable : a boolean value that says if entity is breakable or not.
     * @param world : the reference to the world.
     */
    public AbstractEntity(final Position position, final boolean solid, final boolean breakable, final World world) {
        super(solid, breakable, position);
        this.direction = Direction.STOP;
        this.world = world;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public abstract Rectangle2D getBounds();

    /**
     * {@inheritDoc}
     */
    @Override
    public void setSpaceX(final double nValue) {
        this.spaceX = nValue;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void setSpaceY(final double spaceY) {
        this.spaceY = spaceY;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public double getSpaceX() {
        return this.spaceX;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public double getSpaceY() {
        return this.spaceY;
    }

    /**
     * Direction getter.
     * @return current direction
     */
    public Direction getDirection() {
        return this.direction;
    }

    /**
     * Gets the world.
     * @return world that contains {@code AbstractEntity}
     */
    public World getWorld() {
        return this.world;
    }

    /**
     * Direction setter.
     * @param way to set
     */
    public void setDirection(final Direction way) {
        this.direction = way;
    }

}
