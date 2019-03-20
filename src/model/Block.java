package model;

import java.awt.Graphics2D;
import java.awt.Rectangle;

import graphics.BlockGraphicComponent;
import graphics.GraphicsComponent;
import utilities.Position;

/**
 * This class contains all informations about a block.
 */
public class Block extends AbstractStillObject {

    private final GraphicsComponent graphicComponent;
    /**
     * Constructor.
     * @param breakable : the possibility to break the block
     * @param position : block's position
     */
    public Block(final boolean breakable, final Position position) {
        super(true, breakable, position);
        this.graphicComponent = new BlockGraphicComponent(breakable);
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
        this.graphicComponent.render(g, super.getPosition());
    }

}
