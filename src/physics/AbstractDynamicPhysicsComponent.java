package physics;

import java.awt.geom.Rectangle2D;
import java.util.Set;

import graphics.SpriteSheet;
import model.GameObject;

/**
 * Class to manage any dynamic entity physics.
 */
public abstract class AbstractDynamicPhysicsComponent extends AbstractPhysicsComponent {

    private static final int POSITION_ADJUSTMENT = 10;
    private static final int HEIGHT_ADJUSTMENT = 5;
    private static final int WIDTH_ADJUSTMENT = 20;

    /**
     * Constructor.
     * @param entity : to manage its physics
     */
    public AbstractDynamicPhysicsComponent(final GameObject entity) {
        super(entity);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void checksCollisions(final Set<? extends GameObject> set) {
        //COMMIT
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
        //COMMIT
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
        //COMMIT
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
        //COMMIT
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
        //COMMIT
        return new Rectangle2D.Double(super.getObject().getPosition().getX() + SpriteSheet.SPRITE_SIZE_IN_GAME
                                                                             - HEIGHT_ADJUSTMENT,
                                      super.getObject().getPosition().getY() + POSITION_ADJUSTMENT,
                                      HEIGHT_ADJUSTMENT,
                                      SpriteSheet.SPRITE_SIZE_IN_GAME - WIDTH_ADJUSTMENT);
    }
}
