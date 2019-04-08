package graphics;

import java.awt.Graphics2D;

import game.theme.AbstractEntitySprites;
import model.AbstractEntity;
import model.Block;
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
        if (!super.getEntity()
                  .getWorld()
                  .getBlocks()
                  .stream()
                  .map(b -> b.getPosition())
                  .anyMatch(p -> p.equals(new Position(super.getEntity()
                                                            .getPosition()
                                                            .setInTile(super.getEntity().getPosition()))))) {
            super.render(graphics);
        }
    }

}
