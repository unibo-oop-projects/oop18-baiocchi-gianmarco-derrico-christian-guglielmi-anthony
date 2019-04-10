package physics;

import game.engine.GameEngineImpl;
import graphics.SpriteSheet;
import model.DynamicObject;
import utilities.FrameSizeUtils;
import utilities.Pair;
import utilities.Position;

/**
 * Class to manage any dynamic entity physics.
 */
public abstract class AbstractDynamicPhysicsComponent extends AbstractPhysicsComponent {

    private static final double MILLISECONDS_TO_SECONDS = 0.001;
    private static final int UPPER_BOUND = FrameSizeUtils.getEdgeLength() - (2 * SpriteSheet.SPRITE_SIZE_IN_GAME);
    private static final int LOWER_BOUND = 0 + SpriteSheet.SPRITE_SIZE_IN_GAME;

    private final DynamicObject entity;

    /**
     * Constructor.
     * @param entity : to manage its physics
     */
    public AbstractDynamicPhysicsComponent(final DynamicObject entity) {
        super(entity);
        this.entity = entity;
    }

    /**
     * Movement method that takes in input elapsed time to calculate
     * how much distance to run.
     * @param elapsedTime passed by last movement
     */
    public void move(final long elapsedTime) {
        final Position previousPos = super.getObject().getPosition();
        final double time = elapsedTime * MILLISECONDS_TO_SECONDS;
        double velX = 0;
        double velY = 0;
        if (time > 0) {
            velX = this.entity.getSpaceX() / time;
            velY = this.entity.getSpaceY() / time;
        }
        final Pair<Double, Double> deltas = this.getDeltas(new Pair<>(velX, velY), time, previousPos);
        this.entity.getPosition().setX(this.entity.getPosition().getX() + deltas.getFirst());
        this.entity.getPosition().setY(this.entity.getPosition().getY() + deltas.getSecond());
    }

    private Pair<Double, Double> getDeltas(final Pair<Double, Double> velocity, final double time, final Position previousPos) {
        double deltaX = (velocity.getFirst() / GameEngineImpl.FPS) * time;
        double deltaY = (velocity.getSecond() / GameEngineImpl.FPS) * time;
        if (previousPos.getX() + deltaX >= UPPER_BOUND) {
            deltaX = UPPER_BOUND - previousPos.getX();
        } else if (previousPos.getX() + deltaX <= LOWER_BOUND) {
            deltaX = LOWER_BOUND - previousPos.getX();
        }
        if (previousPos.getY() + deltaY >= UPPER_BOUND) {
            deltaY = UPPER_BOUND - previousPos.getY();
        } else if (previousPos.getY() + deltaY <= LOWER_BOUND) {
            deltaY = LOWER_BOUND - previousPos.getY();
        }
        return new Pair<>(deltaX, deltaY);
    }
}
