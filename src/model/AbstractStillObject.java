package model;

import java.awt.Graphics2D;
import java.awt.Rectangle;

import utilities.Position;

/**
 *  It defines an object with no movement.
 */
public abstract class AbstractStillObject implements GameObject {

    private final boolean solidity;
    private final boolean breakable;

    /**
     * Constructor.
     * @param solidity : the solidity of object's body
     * @param breakable : the possibility to break the object
     */
    public AbstractStillObject(final boolean solidity, final boolean breakable) {
        this.solidity = solidity;
        this.breakable = breakable;
    }
    /**
     * {@inheritDoc}
     */
    @Override
    public Position getPosition() {
        // TODO Auto-generated method stub
        return null;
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
        return this.solidity;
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
    public void render(final Graphics2D g) {
        // TODO Auto-generated method stub
    }

}
