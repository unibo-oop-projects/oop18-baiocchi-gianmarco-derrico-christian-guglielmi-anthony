package physics;

import java.util.Set;

import model.AbstractStillObject;
import model.GameObject;

/**
 * 
 *
 */
public class FlamePhysicsComponent extends AbstractPhysicsComponent {

    /**
     * 
     * @param entity 
     */
    public FlamePhysicsComponent(final GameObject entity) {
        super(entity);
    }

    @Override
    public void checkWallsCollisions(final Set<AbstractStillObject> walls) {
        // TODO Auto-generated method stub

    }

}
