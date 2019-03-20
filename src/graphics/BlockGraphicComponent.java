package graphics;

import java.awt.Graphics2D;

import utilities.Position;

/**
 * This class represents the graphic of a block. 
 */
public class BlockGraphicComponent implements GraphicsComponent {

    private static final int BREAKABLE_BLOCK_X = 3;
    private static final int BREAKABLE_BLOCK_Y = 1;
    private static final int UNBREAKABLE_BLOCK_X = 2;
    private static final int UNBREAKABLE_BLOCK_Y = 1;
    private Sprite sprite;
    private final int x;
    private final int y;

    /**
     * Constructor.
     * @param breakable : the possibility to break the block
     */
    public BlockGraphicComponent(final boolean breakable) {
        this.x = breakable ? BREAKABLE_BLOCK_X : UNBREAKABLE_BLOCK_X;
        this.y = breakable ? BREAKABLE_BLOCK_Y : UNBREAKABLE_BLOCK_Y;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void render(final Graphics2D g, final Position position) {
        g.drawImage(this.sprite.getBufferedImage(), this.x, this.y, SpriteSheet.SPRITE_SIZE_IN_GAME, 
                SpriteSheet.SPRITE_SIZE_IN_GAME, null);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void loadSprites(final SpriteSheet sheet) {
        this.sprite = new Sprite(sheet, this.x, this.y);
    }

}
