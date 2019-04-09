package physics;

import java.util.Set;

import model.Flame;
import model.GameObject;
import model.World;

/**
 *
 *
 */
public class FlamePhysicsComponent extends AbstractPhysicsComponent {

    private final Flame entity;
    /**
     *
     * @param entity reference
     */
    public FlamePhysicsComponent(final GameObject entity) {
        super(entity);
        this.entity = (Flame) entity;
    }

    @Override
    public final void checksCollisions(final Set<? extends GameObject> objects) {
        final World world = this.entity.getBomb().getWorld();
        objects.stream().filter(object -> object.isBreakable())
                      .filter(a -> a.getBounds().intersects(this.getBounds()))
                      .forEach(objectToErase -> world.getBlocks().remove(objectToErase));
    }

}
