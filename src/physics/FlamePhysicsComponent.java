package physics;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import main.GameMain;
import model.Bomb;
import model.Flame;
import model.GameObject;
import model.Player;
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
        detonateBomb(world.getBombs(), world);
        killPlayer(world.getPlayer());
        removeBurntObjects(getBurntObjectWithoutBombs(objects, world).iterator(), world);
    }

    private List<? extends GameObject> getBurntObjectWithoutBombs(final Set<? extends GameObject> objects,
            final World world) {
        return objects.stream().filter(object -> object.isBreakable()).filter(obj -> !world.getBombs().contains(obj))
                .filter(a -> a.getBounds().intersects(this.getBounds())).collect(Collectors.toList());
    }

    private void removeBurntObjects(final Iterator<? extends GameObject> burntObjects, final World world) {
        while (burntObjects.hasNext()) {
            world.removeObject(burntObjects.next());
        }
    }

    private void detonateBomb(final Collection<Bomb> allBombs, final World world) {
        for (final Bomb bomb : allBombs) {
            if (this.getBounds().intersects(bomb.getBounds())) {
                bomb.getPhysicsComponent().explosion(world);
            }
        }
    }

    private void killPlayer(final Player player) {
        if (this.getBounds().intersects(player.getBounds())) {
            GameMain.GAME_STATE.getGameContext().getGameOver();
        }
    }
}
