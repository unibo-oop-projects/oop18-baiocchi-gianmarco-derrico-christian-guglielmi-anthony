package model;

import java.util.stream.Collectors;

import game.theme.EnemySprites;
import physics.DynamicPhysicsComponent;
import physics.DynamicPhysicsComponentImpl;
import utilities.Position;

/**
 * This class implements Balloom Enemy as an extension of {@link GhostEnemy}.
 * The enemy's behavior is the same as {@link GhostEnemy}, but it can't overcame {@link Block}.
 */
public class BalloomEnemy extends GhostEnemy {

    private final DynamicPhysicsComponent balloomPhysicComponent;

    /**
     * Builds {@code BalloomEnemy}.
     * @param position : Enemy's position
     * @param solid : indicates "solidity" of enemy
     * @param breakable : indicates that enemy can be killed by {@link Bomb}
     * @param sprites : enemy {@link EnemySprites}.
     * @param world : {@link World} where enemy is.
     */
    public BalloomEnemy(final Position position, final boolean solid, final boolean breakable, final EnemySprites sprites, final World world) {
        super(position, solid, breakable, sprites, world);
        this.balloomPhysicComponent = new DynamicPhysicsComponentImpl(this);
    }

    /**
     * {@inheritDoc}
     **/
     @Override
     public void update(final long elapsedTime) {
         super.update(elapsedTime);
         this.balloomPhysicComponent.checksCollisions(super.getWorld()
                                                           .getAllGameObjects()
                                                           .stream()
                                                           .filter(o -> this.getWorld().getBombs().contains(o)
                                                                        || this.getWorld().getBlocks().contains(o))
                                                           .collect(Collectors.toSet()));
     }

}
