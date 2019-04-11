package physics;

import model.DynamicObject;

/**
 * Class to manage any dynamic entity physics.
 */
public abstract class AbstractDynamicPhysicsComponent extends AbstractPhysicsComponent {

    private static final double MILLISECONDS_TO_SECONDS = 0.001;

    /**
     * Constructor.
     * @param entity : to manage its physics
     */
    public AbstractDynamicPhysicsComponent(final DynamicObject entity) {
        super(entity);
    }

}
