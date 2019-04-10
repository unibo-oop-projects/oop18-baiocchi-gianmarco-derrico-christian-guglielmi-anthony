package physics;

import java.util.Set;

import model.AbstractEntity;
import model.GameObject;

/**
 * This class realizes {@link PhysicComponent} for all the enemies in the game.
 *
 */
public class EnemyPhysicsComponent extends AbstractDynamicPhysicsComponent {

    /**
     * Builds {@code EnemyPhysicsComponent}.
     * @param entity : enemy that gets the {@link PhysicComponent}.
     */
    public EnemyPhysicsComponent(final AbstractEntity entity) {
        super(entity);
    }

    @Override
    public void checksCollisions(final Set<? extends GameObject> walls) {
        // TODO Auto-generated method stub

    }

}
