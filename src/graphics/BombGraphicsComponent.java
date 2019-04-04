package graphics;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;

import game.theme.BombSprites;
import model.Bomb;

/**
 * Graphic component that renders the bomb.
 */
public class BombGraphicsComponent extends AbstractFlameBombGraphicsComponent implements GraphicsComponent {

    private final BombSprites bombSprites;
    private final Bomb bomb;

    /**
     * Constructor to initialize bomb's sprites.
     * @param bomb reference
     * @param sprites for the bomb
     */
    public BombGraphicsComponent(final Bomb bomb, final BombSprites sprites) {
        super();
        this.bombSprites = sprites;
        this.bomb = bomb;
    }

    /**
     * Bomb rendering animation.
     */
    @Override
    public void render(final Graphics2D g) {
        super.nextFrame();
        g.drawImage(this.bombSprites.getSprites().get(super.getFrame()).getBufferedImage(),
                    AffineTransform.getTranslateInstance(this.bomb.getPosition().getX(),
                                                         this.bomb.getPosition().getY()), null);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void resetFrameCounter() {
        if (super.getUpdateFrame() >= this.bombSprites.getNumMaxSprites()) {
            super.setUpdateFrame(0);
        }
    }
}
