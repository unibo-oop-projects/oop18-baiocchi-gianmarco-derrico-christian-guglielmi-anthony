package model;


import utilities.Position;

/**
 * This class manage common methods and fields of all game objects.
 */
public abstract class AbstractGameObject implements GameObject {

    private final boolean breakable;
    private final Position position;

    /**
     * Constructor.
     * @param breakable : the possibility to break the object
     * @param position : object's position
     */
    public AbstractGameObject(final boolean breakable, final Position position) {
        this.breakable = breakable;
        this.position = position;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Position getPosition() {
        return this.position;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean isBreakable() {
        return this.breakable;
    }

}
