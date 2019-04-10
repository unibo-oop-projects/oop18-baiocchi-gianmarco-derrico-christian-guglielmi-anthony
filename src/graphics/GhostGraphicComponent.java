package graphics;

import java.awt.Graphics2D;
import java.util.Set;

import game.theme.AbstractEntitySprites;
import model.AbstractEntity;
import model.BalloomEnemy;
import model.Block;
import model.Bomb;
import model.GameObject;
import model.GhostEnemy;
import utilities.Position;

/**
 * This class realizes the {@link GraphicsComponent} for {@link GhostEnemy}.
 */
public class GhostGraphicComponent extends DynamicEntityGraphicsComponent {

    /**
     * Builds {@code GhostGraphicComponent}.
     * @param entity : {@link GhostEnemy} to draw.
     * @param sprites : Ghost sprite images.
     */
    public GhostGraphicComponent(final AbstractEntity entity, final AbstractEntitySprites sprites) {
        super(entity, sprites);
    }

    /**
     * Renders {@link BalloomEnemy} only if they are not on a {@link Block}.
     */
    @Override
    public void render(final Graphics2D graphics) {
        final Set<? extends GameObject> obj = super.getEntity().getWorld().getAllGameObjects();
        if (!obj.stream()
               .filter(o -> o.getClass().equals(Bomb.class) || o.getClass().equals(Block.class))
               .map(m -> m.getPosition())
               .anyMatch(p -> p.equals(new Position(super.getEntity()
                                                         .getPosition()
                                                         .setInTile(super.getEntity().getPosition()))))) {
            super.render(graphics);
        }
//)
//        if (super.getEntity()
//                  .getWorld()
//                  .get
//                  .stream()
//                  .anyMatch(p -> p.equals(new Position(super.getEntity()
//                                                            .getPosition()
//                                                            .setInTile(super.getEntity().getPosition()))))) {
//            super.render(graphics);
//        }
    }

}
