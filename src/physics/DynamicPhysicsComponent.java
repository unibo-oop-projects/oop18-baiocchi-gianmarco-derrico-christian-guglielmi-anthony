package physics;

import java.awt.geom.Rectangle2D;
import java.util.Set;

import game.engine.GameEngineImpl;
import graphics.SpriteSheet;
import model.DynamicObject;
import model.GameObject;
import model.WorldImpl;
import utilities.Pair;
import utilities.Position;

/**
 * Class to manage any dynamic entity physics.
 */
public class DynamicPhysicsComponent extends AbstractPhysicsComponent {

    private static final double MILLISECONDS_TO_SECONDS = 0.001;
    private static final int POSITION_ADJUSTMENT = 10;
    private static final int HEIGHT_ADJUSTMENT = 5;
    private static final int WIDTH_ADJUSTMENT = 20;

    private final DynamicObject entity;

    /**
     * Constructor.
     * @param entity : to manage its physics
     */
    public DynamicPhysicsComponent(final DynamicObject entity) {
        super(entity);
        this.entity = entity;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void checksCollisions(final Set<? extends GameObject> set) {
        set.forEach(wall -> {
            if (wall.getBounds().intersects(this.getTopBound())) {
                super.getObject().getPosition().setY(wall.getPosition().getY() + SpriteSheet.SPRITE_SIZE_IN_GAME);
            } else if (wall.getBounds().intersects(this.getLowerBound())) {
                super.getObject().getPosition().setY(wall.getPosition().getY() - SpriteSheet.SPRITE_SIZE_IN_GAME);
            } else if (wall.getBounds().intersects(this.getRightBound())) {
                super.getObject().getPosition().setX(wall.getPosition().getX() - SpriteSheet.SPRITE_SIZE_IN_GAME);
            } else if (wall.getBounds().intersects(this.getLeftBound())) {
                super.getObject().getPosition().setX(wall.getPosition().getX() + SpriteSheet.SPRITE_SIZE_IN_GAME);
            }
        });
    }

    /**
     * Get a rectangle.
     * @return a rectangle to check a higher bound collision
     */
    public Rectangle2D getTopBound() {
        return new Rectangle2D.Double(super.getObject().getPosition().getX() + POSITION_ADJUSTMENT,
                                      super.getObject().getPosition().getY(),
                                      SpriteSheet.SPRITE_SIZE_IN_GAME - WIDTH_ADJUSTMENT,
                                      HEIGHT_ADJUSTMENT);
    }

    /**
     * Get a rectangle.
     * @return a rectangle to check a lower bound collision
     */
    public Rectangle2D getLowerBound() {
        return new Rectangle2D.Double(super.getObject().getPosition().getX() + POSITION_ADJUSTMENT,
                                      super.getObject().getPosition().getY() + SpriteSheet.SPRITE_SIZE_IN_GAME
                                                                             - HEIGHT_ADJUSTMENT,
                                      SpriteSheet.SPRITE_SIZE_IN_GAME - WIDTH_ADJUSTMENT,
                                      HEIGHT_ADJUSTMENT);
    }

    /**
     * Get a rectangle.
     * @return a rectangle to check a left bound collision
     */
    public Rectangle2D getLeftBound() {
        return new Rectangle2D.Double(super.getObject().getPosition().getX(),
                                      super.getObject().getPosition().getY() + POSITION_ADJUSTMENT,
                                      HEIGHT_ADJUSTMENT,
                                      SpriteSheet.SPRITE_SIZE_IN_GAME - WIDTH_ADJUSTMENT);
    }

    /**
     * Get a rectangle.
     * @return a rectangle to check a right bound collision
     */
    public Rectangle2D getRightBound() {
        return new Rectangle2D.Double(super.getObject().getPosition().getX() + SpriteSheet.SPRITE_SIZE_IN_GAME
                                                                             - HEIGHT_ADJUSTMENT,
                                      super.getObject().getPosition().getY() + POSITION_ADJUSTMENT,
                                      HEIGHT_ADJUSTMENT,
                                      SpriteSheet.SPRITE_SIZE_IN_GAME - WIDTH_ADJUSTMENT);
    }


    /**
     * Moves the DynamicObject.
     * @param elapsedTime : time between two frames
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
        super.getObject().getPosition().setX(super.getObject().getPosition().getX() + deltas.getFirst());
        super.getObject().getPosition().setY(super.getObject().getPosition().getY() + deltas.getSecond());
    }

    private Pair<Double, Double> getDeltas(final Pair<Double, Double> velocity, final double time, final Position previousPos) {
        double deltaX = (velocity.getFirst() / GameEngineImpl.FPS) * time;
        double deltaY = (velocity.getSecond() / GameEngineImpl.FPS) * time;
        if (previousPos.getX() + deltaX >= WorldImpl.SCENE_UPPER_BOUND) {
            deltaX = WorldImpl.SCENE_UPPER_BOUND - previousPos.getX();
        } else if (previousPos.getX() + deltaX <= WorldImpl.SCENE_LOWER_BOUND) {
            deltaX = WorldImpl.SCENE_LOWER_BOUND - previousPos.getX();
        }
        if (previousPos.getY() + deltaY >= WorldImpl.SCENE_UPPER_BOUND) {
            deltaY = WorldImpl.SCENE_UPPER_BOUND - previousPos.getY();
        } else if (previousPos.getY() + deltaY <= WorldImpl.SCENE_LOWER_BOUND) {
            deltaY = WorldImpl.SCENE_LOWER_BOUND - previousPos.getY();
        }
        return new Pair<>(deltaX, deltaY);
    }
}
