package model;

import java.awt.Graphics2D;

import utilities.Position;

/**
 * This class represents the bomb, with its components.
 */
public class Bomb extends AbstractStillObject implements AliveObject {

    /**
     * Creates the bomb entity.
     * 
     * @param solidity  set if it's solid or not
     * @param breakable set if it's breakable or not
     * @param position  set entity position
     */
    public Bomb(final boolean solidity, final boolean breakable, final Position position) {
        super(solidity, breakable, position);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void render(final Graphics2D g) {
        // TODO Auto-generated method stub
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void update(final long elapsedTime) {
        // TODO Auto-generated method stub
    }
}
