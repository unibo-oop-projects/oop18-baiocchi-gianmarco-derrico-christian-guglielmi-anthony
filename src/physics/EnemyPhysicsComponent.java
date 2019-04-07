package physics;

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
    public EnemyPhysicsComponent(final GameObject entity) {
        super(entity);
    }

}
