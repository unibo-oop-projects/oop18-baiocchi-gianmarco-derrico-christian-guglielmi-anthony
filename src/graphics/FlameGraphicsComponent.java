package graphics;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;

import game.theme.FlameSprites;
import model.Flame;

/**
 * Graphic component that renders the flames.
 */
public class FlameGraphicsComponent extends AbstractFlameBombGraphicsComponent implements GraphicsComponent {

    private final FlameSprites flameSprites;
    private final Flame flame;

    /**
     * Constructor to initialize flame's sprites.
     * @param flame reference
     * @param sprites for the bomb
     */
    public FlameGraphicsComponent(final Flame flame, final FlameSprites sprites) {
        super();
        this.flameSprites = sprites;
        this.flame = flame;
    }

    /**
     * Flame rendering animation.
     */
    @Override
    public void render(final Graphics2D g) {
        super.nextFrame();
        g.drawImage(this.flameSprites.getSprites().get(super.getFrame()).getBufferedImage(),
                AffineTransform.getTranslateInstance(this.flame.getPosition().getX(),
                                                     this.flame.getPosition().getY()), null);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    protected void resetFrameCounter() {
        if (super.getUpdateFrame() >= this.flameSprites.getNumMaxSprites()) {
            super.setUpdateFrame(this.flameSprites.getNumMaxSprites() - 1);
        }
    }
}
