package graphics;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;

import game.engine.GameEngineImpl;
import game.theme.PlayerSprites;
import model.Player;
import physics.Direction;

/**
 * Player graphics component.
 */
public class PlayerGraphicsComponent implements GraphicsComponent {

    private static final int STOP_FRAME_DELAY = 15;
    private static final int MOVE_FRAME_DELAY = Math.round(GameEngineImpl.FPS / 20);
    private static final int COUNTER_FRAME_LIMITER = 30;

    private final PlayerSprites playerSprites;
    private final Player player;
    private int frame;
    private int updateFrame;

    /**
     * Constructor to initialize player's sprites and his reference.
     * @param player reference
     * @param sprites for the player
     */
    public PlayerGraphicsComponent(final Player player, final PlayerSprites sprites) {
        this.player = player;
        this.playerSprites = sprites;
        this.frame = 0;
        this.updateFrame = 0;
    }

    /**
     * Player rendering animations.
     */
    @Override
    public void render(final Graphics2D g) {
        this.nextFrame();
        switch (this.player.getDirection()) {
        case STOP:
            g.drawImage(this.playerSprites.getStopSprites().get(this.frame).getBufferedImage(),
                        AffineTransform.getTranslateInstance(this.player.getPosition().getX(),
                                                             this.player.getPosition().getY()), null);
            break;
        case UP:
            g.drawImage(this.playerSprites.getUpSprites().get(this.frame).getBufferedImage(),
                        AffineTransform.getTranslateInstance(this.player.getPosition().getX(),
                                                             this.player.getPosition().getY()), null);
            break;
        case RIGHT:
            g.drawImage(this.playerSprites.getRightSprites().get(this.frame).getBufferedImage(),
                        AffineTransform.getTranslateInstance(this.player.getPosition().getX(),
                                                             this.player.getPosition().getY()), null);
            break;
        case LEFT:
            g.drawImage(this.playerSprites.getLeftSprites().get(this.frame).getBufferedImage(),
                        AffineTransform.getTranslateInstance(this.player.getPosition().getX(),
                                                             this.player.getPosition().getY()), null);
            break;
        case DOWN:
            g.drawImage(this.playerSprites.getDownSprites().get(this.frame).getBufferedImage(),
                        AffineTransform.getTranslateInstance(this.player.getPosition().getX(),
                                                             this.player.getPosition().getY()), null);
            break;
        default:
            break;
        }
    }

    private void nextFrame() {
        if (this.player.getDirection() != Direction.STOP) {
            this.nextMoveFrame();
        } else {
            this.nextStopFrame();
        }
    }

    private void nextMoveFrame() {
        this.updateFrame += 1;
        if (this.updateFrame % MOVE_FRAME_DELAY == 0) {
            this.frame += 1;
            this.frame = this.frame >= this.playerSprites.getMaxSizeSprites() ? 0 : this.frame;
        }
        this.resetFrameCounter();
    }

    private void nextStopFrame() {
        this.updateFrame += 1;
        this.frame = this.updateFrame < STOP_FRAME_DELAY ? 0 : 1;
        this.resetFrameCounter();
    }

    private void resetFrameCounter() {
        this.updateFrame = this.updateFrame >= COUNTER_FRAME_LIMITER ? 0 : this.updateFrame;
    }
}
