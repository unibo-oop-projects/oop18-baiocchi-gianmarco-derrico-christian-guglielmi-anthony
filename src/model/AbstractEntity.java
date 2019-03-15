package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import input.Command;
import utilities.Position;

/**
 * This class is an abstract implementation of {@link DynamicObject}.
 * It defines a generic dynamic game entities.
 */
public abstract class AbstractEntity implements DynamicObject {

    private final List<Command> commandQueue;
    private Position entityPosition;
    private final boolean solid;
    private final boolean breakable;
    /*private Direction direction;
    private double spaceX;
    private double spaceY;*/

    /**
     * Constructor.
     * @param position : initial entity position.
     * @param solid : a boolean value that says if entity is solid or not.
     * @param breakable : a boolean value that says if entity is breakable or not.
     */
    public AbstractEntity(final Position position, final boolean solid, final boolean breakable) {
        this.commandQueue = new ArrayList<>();
        this.entityPosition = new Position(position.getX(), position.getY());
        this.solid = solid;
        this.breakable = breakable;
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
     * {@inheritDoc}
     */
    @Override
    public void move() {
        //to be implemented.
    }

    /**
     * Gets the command queue.
     * @return
     * entity's command queue.
     */
    public List<Command> getCommandQueue() {
        return Collections.unmodifiableList(this.commandQueue);
    }

}
