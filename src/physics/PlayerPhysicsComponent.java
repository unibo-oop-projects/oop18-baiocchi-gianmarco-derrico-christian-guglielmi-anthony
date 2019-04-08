package physics;

import model.Player;

/**
 * Player physics component.
 */
public class PlayerPhysicsComponent extends AbstractDynamicPhysicsComponent {

    /**
     * Constructor.
     * @param player reference
     */
    public PlayerPhysicsComponent(final Player player) {
        super(player);
    }
}
