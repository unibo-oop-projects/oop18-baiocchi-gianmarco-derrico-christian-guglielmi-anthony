package model;

import java.awt.Graphics2D;
import java.awt.Rectangle;

import utilities.Position;

/**
 * 
 */
public class Block extends AbstractStillObject {

//    private final GraphicsComponent graphicComponent;
    /**
     * Constructor.
     * @param breakable : the possibility to break the block
     * @param position : block's position
     */
    public Block(final boolean breakable, final Position position) {
        super(true, breakable, position);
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
    public void render(final Graphics2D g) {
        // TODO Auto-generated method stub

    }

}
