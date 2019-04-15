package model;

import java.awt.Graphics2D;

import game.theme.EnemySprites;
import graphics.DynamicEntityGraphicsComponent;
import graphics.GraphicsComponent;
import utilities.Position;

/**
 * This class implements Balloom Enemy as an extension of {@link GhostEnemy}.
 * The enemy's behavior is the same as {@link GhostEnemy}, but it can't overcame {@link Block}.
 */
public class BalloomEnemy extends AbstractEnemy {

    private final GraphicsComponent gfxEnemyComponent;

    /**
     * Builds {@code BalloomEnemy}.
     * @param position Enemy's position
     * @param breakable indicates that enemy can be killed by {@link Bomb}
     * @param sprites enemy {@link EnemySprites}.
     * @param world {@link World} where enemy is.
     * @param distance distance covered in a second by the enemy.
     */
    public BalloomEnemy(final Position position, final Solidity breakable, final EnemySprites sprites, final World world, final double distance) {
        super(position, breakable, world, distance);
        this.gfxEnemyComponent = new DynamicEntityGraphicsComponent(this, sprites);
    }

    /**
     * {@inheritDoc}
     **/
     @Override
     public void update(final long elapsedTime) {
         super.update(elapsedTime);
         super.checkPhysicalCollision();
     }

    /**
     * {@inheritDoc}.
     */
    @Override
    public void render(final Graphics2D g) {
        this.gfxEnemyComponent.render(g);
    }

}
