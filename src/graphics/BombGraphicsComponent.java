package graphics;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;

import game.theme.BombSprites;
import model.Bomb;

/**
 * Graphic component that renders the bomb.
 */
public class BombGraphicsComponent implements GraphicsComponent {

    private static final int FRAME_DELAY = 3;

    private int frame;
    private int updateFrame;
    private final BombSprites bombSprites;
    private final Bomb bomb;

    /**
     * Constructor to initialize bomb's sprites.
     * @param bomb reference
     * @param sprites for the bomb
     */
    public BombGraphicsComponent(final Bomb bomb, final BombSprites sprites) {
        this.frame = 0;
        this.updateFrame = 0;
        this.bombSprites = sprites;
        this.bomb = bomb;
    }

    /**
     * Bomb rendering animation.
     */
    @Override
    public void render(final Graphics2D g) {
        this.nextFrame();
        g.drawImage(this.bombSprites.getSprites().get(this.frame).getBufferedImage(),
                    AffineTransform.getTranslateInstance(this.bomb.getPosition().getX(),
                                                         this.bomb.getPosition().getY()), null);
    }

    private void nextFrame() {
        this.updateFrame++;
        if (this.updateFrame % FRAME_DELAY == 0) {
            this.frame++;
        }
        this.resetFrameCounter();
    }

    private void resetFrameCounter() {
        this.updateFrame = this.updateFrame >= this.bombSprites.getNumMaxSprites() ? 0 : this.updateFrame;
    }
}
