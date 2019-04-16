package game.graphics;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;

import game.engine.GameEngineImpl;
import game.objects.entities.AbstractEntity;
import game.physics.Direction;
import game.theme.AbstractEntitySprites;

/**
 * Graphics component for any dynamic entity that it moves.
 */
public class DynamicEntityGraphicsComponent implements GraphicsComponent {

    private static final int DIVISION_BY_ZERO_PROTECTION = 1;
    private static final int MOVE_FRAME_DELAY = Math.round(GameEngineImpl.FPS / 15) + DIVISION_BY_ZERO_PROTECTION;
    private static final int STOP_FRAME_DELAY = Math.round(GameEngineImpl.FPS / 2) + DIVISION_BY_ZERO_PROTECTION;
    private static final int COUNTER_FRAME_LIMITER = STOP_FRAME_DELAY * 2;

    private final AbstractEntity entity;
    private final AbstractEntitySprites sprites;
    private int frame;
    private int updateFrame;

    /**
     * Creates {@code DynamicEntityGraphicsComponent}.
     *
     * @param entity reference to take its direction
     * @param sprites for player and entity animations
     */
    public DynamicEntityGraphicsComponent(final AbstractEntity entity,
                                          final AbstractEntitySprites sprites) {
        this.sprites = sprites;
        this.entity = entity;
        this.frame = 0;
        this.updateFrame = 0;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void render(final Graphics2D g) {
        this.nextFrame();
        switch (this.entity.getPhysics().getVelocity().getDirection()) {
        case STOP:
            g.drawImage(this.sprites.getStopSprites().get(this.frame).getImage(),
                        AffineTransform.getTranslateInstance(this.entity.getPosition().getX(),
                                                             this.entity.getPosition().getY()), null);
            break;
        case UP:
            g.drawImage(this.sprites.getUpSprites().get(this.frame).getImage(),
                        AffineTransform.getTranslateInstance(this.entity.getPosition().getX(),
                                                             this.entity.getPosition().getY()), null);
            break;
        case RIGHT:
            g.drawImage(this.sprites.getRightSprites().get(this.frame).getImage(),
                        AffineTransform.getTranslateInstance(this.entity.getPosition().getX(),
                                                             this.entity.getPosition().getY()), null);
            break;
        case LEFT:
            g.drawImage(this.sprites.getLeftSprites().get(this.frame).getImage(),
                        AffineTransform.getTranslateInstance(this.entity.getPosition().getX(),
                                                             this.entity.getPosition().getY()), null);
            break;
        case DOWN:
            g.drawImage(this.sprites.getDownSprites().get(this.frame).getImage(),
                        AffineTransform.getTranslateInstance(this.entity.getPosition().getX(),
                                                             this.entity.getPosition().getY()), null);
            break;
        default:
            break;
        }
    }

    private void nextFrame() {
        if (this.entity.getPhysics().getVelocity().getDirection() != Direction.STOP) {
            this.nextMoveFrame();
        } else {
            this.nextStopFrame();
        }
    }

    private void nextMoveFrame() {
        this.updateFrame += 1;
        if (this.updateFrame % MOVE_FRAME_DELAY == 0) {
            this.frame += 1;
            this.frame = this.frame >= this.sprites.getMaxSizeSprites() ? 0 : this.frame;
        }
        this.resetUpdateFrameCounter();
    }

    private void nextStopFrame() {
        this.updateFrame += 1;
        this.frame = this.updateFrame < STOP_FRAME_DELAY ? 0 : 1;
        this.resetUpdateFrameCounter();
    }

    private void resetUpdateFrameCounter() {
        this.updateFrame = this.updateFrame >= COUNTER_FRAME_LIMITER ? 0 : this.updateFrame;
    }

    /**
     * Gets the entity's container.
     * @return the reference to the container.
     */
    public AbstractEntity getEntity() {
        return this.entity;
    }

}
