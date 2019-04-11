package physics;

import model.AbstractEntity;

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

}
