package model;

import java.awt.Graphics2D;

import utilities.Position;

/**
 * This class represents the flame, with its components.
 */
public class Flame extends AbstractStillObject implements AliveObject {

    /**
     * Creates the flame entity.
     * 
     * @param solidity  set if it's solid or not
     * @param breakable set if it's breakable or not
     * @param position  set entity position
     */
    public Flame(final boolean solidity, final boolean breakable, final Position position) {
        super(solidity, breakable, position);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void render(final Graphics2D g) {
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void update(final long elapsedTime) {
    }
}
