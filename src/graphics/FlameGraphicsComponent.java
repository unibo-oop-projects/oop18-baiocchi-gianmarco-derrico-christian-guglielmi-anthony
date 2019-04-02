package graphics;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;

import game.theme.FlameSprites;
import model.Flame;

/**
 * Graphic component that renders the flames.
 */
public class FlameGraphicsComponent implements GraphicsComponent {

    private static final int FRAME_DELAY = 4;

    private int frame;
    private int updateFrame;
    private final FlameSprites flameSprites;
    private final Flame flame;

    /**
     * Constructor to initialize flame's sprites.
     * @param flame reference
     * @param sprites for the bomb
     */
    public FlameGraphicsComponent(final Flame flame, final FlameSprites sprites) {
        this.flameSprites = sprites;
        this.frame = 0;
        this.updateFrame = 0;
        this.flame = flame;
    }

    /**
     * Flame rendering animation.
     */
    @Override
    public void render(final Graphics2D g) {
        this.nextFrame();
        g.drawImage(this.flameSprites.getSprites().get(this.frame).getBufferedImage(),
                AffineTransform.getTranslateInstance(this.flame.getPosition().getX(),
                                                     this.flame.getPosition().getY()), null);
    }

    private void nextFrame() {
        this.updateFrame++;
        if (this.updateFrame % FRAME_DELAY == 0) {
            this.frame++;
        }
        this.resetFrameCounter();
    }

    private void resetFrameCounter() {
        this.updateFrame = this.updateFrame >= this.flameSprites.getNumMaxSprites() ? 0
                                             : this.flameSprites.getNumMaxSprites() - 1;
    }
}
