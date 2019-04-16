package model;

import game.theme.EnemySprites;
import utilities.Position;

/**
 * This class implements Balloom Enemy as an extension of {@link GhostEnemy}.
 * The enemy's behavior is the same as {@link GhostEnemy}, but it can't overcame {@link Block}.
 */
public class BalloomEnemy extends AbstractEnemy {

    /**
     * Builds {@code BalloomEnemy}.
     * @param position Enemy's position
     * @param breakable indicates that enemy can be killed by {@link Bomb}
     * @param world {@link World} where enemy is.
     * @param distance distance covered by {@code BalloomEnemy} in a second.
     * @param sprite sprite to draw {@code BalloomEnemy}.
     */
    public BalloomEnemy(final Position position, final Solidity breakable, final World world, final double distance, final EnemySprites sprite) {
        super(position, breakable, world, distance, sprite);
    }

    /**
     * {@inheritDoc}
     **/
     @Override
     public void update(final long elapsedTime) {
         super.update(elapsedTime);
         super.checkPhysicalCollision();
     }

}
