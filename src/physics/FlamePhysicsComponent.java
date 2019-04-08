package physics;

import java.util.Set;

import model.AbstractStillObject;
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
     * @param entity 
     */
    public FlamePhysicsComponent(final GameObject entity) {
        super(entity);
        this.entity = (Flame) entity;
    }

    @Override
    public final void checkWallsCollisions(final Set<AbstractStillObject> walls) {
        final World world = this.entity.getBomb().getWorld();
        walls.stream().filter(wall -> wall.isBreakable())
                      .filter(breakableWall -> breakableWall.getBounds().intersects(this.getBounds()))
                      .forEach(wallToErase -> world.getBlocks().remove(wallToErase));
    }

}
