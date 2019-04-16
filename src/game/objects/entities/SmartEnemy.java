package game.objects.entities;

import java.awt.Graphics2D;

import game.graphics.DynamicEntityGraphicsComponent;
import game.graphics.GraphicsComponent;
import game.input.EnemyInputComponent;
import game.input.SmartInputComponent;
import game.object.Solidity;
import game.objects.blocks.Bomb;
import game.theme.EnemySprites;
import game.utilities.Position;
import game.world.World;

/**
 * This class realizes the smartest enemy of the game, it follows the {@link Player}, if there's a path between them.
 */
public class SmartEnemy extends AbstractEnemy {

    private static final double SMART_TILE_PER_SECOND = 1.5;
    private final EnemyInputComponent smartInputComponent;
    private final GraphicsComponent gfxBalloomComponent;

    /**
     * Builds {@code SmartEnemy}.
     * @param position : enemy's {@link Position}.
     * @param breakable : indicates that this enemy can be killed by {@link Bomb}.
     * @param world : {@link World} that contains {@code SmartEnemy}.
     * @param sprite sprite to draw {@code SmartEnemy}.
     */
    public SmartEnemy(final Position position, final Solidity breakable, final World world, final EnemySprites sprite) {
        super(position, breakable, world);
        this.smartInputComponent = new SmartInputComponent(this, SMART_TILE_PER_SECOND);
        this.gfxBalloomComponent = new DynamicEntityGraphicsComponent(this, sprite);
    }

    /**
     * {@inheritDoc}.
     */
    @Override
    public void update(final long elapsedTime) {
        super.update(elapsedTime);
        super.checkPhysicalCollision();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void processInput() {
        this.generateCommand();
        this.smartInputComponent.processInput();
    }

    private void generateCommand() {
        if (super.isInTileCenter()) {
            this.smartInputComponent.generateCommand();
        }
    }

    /**
     * {@inheritDoc}.
     */
    @Override
    public void render(final Graphics2D g) {
        this.gfxBalloomComponent.render(g);
    }

}
