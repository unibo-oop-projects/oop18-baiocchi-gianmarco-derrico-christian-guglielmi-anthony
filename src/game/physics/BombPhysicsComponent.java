package game.physics;

import java.util.List;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.stream.Collectors;

import game.graphics.SpriteSheet;
import game.object.GameObject;
import game.object.Solidity;
import game.objects.blocks.Bomb;
import game.objects.blocks.Flame;
import game.theme.FlameSprites;
import game.utilities.Position;
import game.world.World;

/**
 *
 *
 */
public class BombPhysicsComponent extends AbstractPhysicsComponent {

    private final BlockingQueue<Flame> flames;
    private final double xPosition;
    private final double yPosition;
    private final Bomb entity;

    /**
     *
     * @param entity reference
     */
    public BombPhysicsComponent(final Bomb entity) {
        super(entity);
        this.xPosition = this.getObject().getPosition().getX();
        this.yPosition = this.getObject().getPosition().getY();
        this.entity = entity;
        this.flames = new LinkedBlockingQueue<>();
    }

    @Override
    public final void checksCollisions(final Set<? extends GameObject> object) {
    }

    /**
     * Generate the bomb explosion.
     *
     * @param world the game world.
     */
    public void explosion(final World world) {
        final FlameSprites flameSprite = world.getTheme().getSprites().getFlame();
        createCenterFlame(new Position(xPosition, yPosition), flameSprite); // center
        createSideFlame(new Position(xPosition + SpriteSheet.SPRITE_SIZE_IN_GAME, yPosition), flameSprite, world); // over
        createSideFlame(new Position(xPosition - SpriteSheet.SPRITE_SIZE_IN_GAME, yPosition), flameSprite, world); // under
        createSideFlame(new Position(xPosition, yPosition + SpriteSheet.SPRITE_SIZE_IN_GAME), flameSprite, world); // right
        createSideFlame(new Position(xPosition, yPosition - SpriteSheet.SPRITE_SIZE_IN_GAME), flameSprite, world); // left
        world.addFlames(flames);
        world.removeObject(this.getObject());
    }

    private void createCenterFlame(final Position bombPosition, final FlameSprites flameSprite) {
        this.flames.add(new Flame(bombPosition, flameSprite, this.entity));
    }

    private void createSideFlame(final Position bombPosition, final FlameSprites flameSprite, final World world) {
        if (isTileFree(bombPosition, world) || isTileBreakable(bombPosition, world)) {
            this.flames.add(new Flame(bombPosition, flameSprite, this.entity));
        }
    }

    private boolean isTileFree(final Position flamePosition, final World world) {
        return world.getFreePosition().contains(flamePosition);
    }

    private boolean isTileBreakable(final Position flamePosition, final World world) {
        final List<Position> breakableBlocks = world.getBlocks().stream()
                                                                .filter(breakable -> breakable.isBreakable()
                                                                                     .equals(Solidity.BREAKABLE))
                                                                .map(block -> block.getPosition())
                                                                .collect(Collectors.toList());
        return breakableBlocks.contains(flamePosition);
    }
}
