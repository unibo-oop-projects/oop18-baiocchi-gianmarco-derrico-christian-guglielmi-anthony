package model;

import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import input.Command;
import physics.Direction;
import utilities.Position;

/**
 * This class is an abstract implementation of {@link DynamicObject}.
 * It defines a generic dynamic game entity.
 */
public abstract class AbstractEntity implements DynamicObject {

    private final List<Command> commandQueue;
    private final Position entityPosition;
    private final boolean solid;
    private final boolean breakable;
    private Direction direction;
    private double spaceX;
    private double spaceY;

    /**
     * Creates AbstractEntity.
     * @param position : initial entity position.
     * @param solid : a boolean value that says if entity is solid or not.
     * @param breakable : a boolean value that says if entity is breakable or not.
     */
    public AbstractEntity(final Position position, final boolean solid, final boolean breakable) {
        this.commandQueue = new ArrayList<>();
        this.entityPosition = new Position(position.getX(), position.getY());
        this.solid = solid;
        this.breakable = breakable;
        this.direction = Direction.STOP;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Position getPosition() {
        return new Position(this.entityPosition.getX(), this.entityPosition.getY());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Rectangle getBounds() {
        // TODO Auto-generated method stub
        return null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean isSolid() {
        return this.solid;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean isBreakable() {
        return this.breakable;
    }

    /**
     * to be added Dynamic Obj.
     * @param nValue : new value for spaceX.
     */
    public void setSpaceX(final double nValue) {
        this.spaceX = nValue;
    }

    /**
     * to be added Dynamic Obj.
     * @param spaceY : new value for spaceY.
     */
    public void setSpaceY(final double spaceY) {
        this.spaceY = spaceY;
    }

    /**
     * to be added DynamicObj interface.
     * @return spaceX.
     */
    public double getSpaceX() {
        return this.spaceX;
    }

    /**
     * to be added DynamicObj interface.
     * @return spaceX.
     */
    public double getSpaceY() {
        return this.spaceY;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void move() {
        //to be implemented.
    }

    /**
     * Gets the command queue.
     * @return entity's command queue.
     */
    public List<Command> getCommandQueue() {
        return Collections.unmodifiableList(this.commandQueue);
    }

    /**
     * Direction getter.
     * @return current direction
     */
    public Direction getDirection() {
        return this.direction;
    }

    /**
     * Direction setter.
     * @param way to set
     */
    public void setDirection(final Direction way) {
        this.direction = way;
    }

}
