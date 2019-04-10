package physics;

import java.util.Set;

import model.GameObject;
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

    @Override
    public void checksCollisions(final Set<? extends GameObject> walls) {
        // TODO Auto-generated method stub
    }
}
