package game.objects.entities;

import java.awt.Graphics2D;

import game.graphics.DynamicEntityGraphicsComponent;
import game.graphics.GraphicsComponent;
import game.input.EnemyInputComponent;
import game.input.RandomInputComponent;
import game.object.Solidity;
import game.objects.blocks.Block;
import game.objects.blocks.Bomb;
import game.theme.EnemySprites;
import game.utilities.Position;
import game.world.World;

/**
 * This class implements Balloom Enemy as an extension of {@link GhostEnemy}.
 * The enemy's behavior is the same as {@link GhostEnemy}, but it can't overcame {@link Block}.
 */
public class BalloomEnemy extends AbstractEnemy {

    private static final double BALLOM_TILE_PER_SECOND = 2;
    private final EnemyInputComponent randomInputComponent;
    private final GraphicsComponent gfxBalloomComponent;

    /**
     * Builds {@code BalloomEnemy}.
     * @param position Enemy's position
     * @param breakable indicates that enemy can be killed by {@link Bomb}
     * @param world {@link World} where enemy is.
     * @param sprite sprite to draw {@code BalloomEnemy}.
     */
    public BalloomEnemy(final Position position, final Solidity breakable, final World world, final EnemySprites sprite) {
        super(position, breakable, world);
        this.randomInputComponent = new RandomInputComponent(this, BALLOM_TILE_PER_SECOND);
        this.gfxBalloomComponent = new DynamicEntityGraphicsComponent(this, sprite);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void processInput() {
        this.generateCommand();
        this.randomInputComponent.processInput();
    }

    private void generateCommand() {
        if (super.clockCommand()) {
            this.randomInputComponent.generateCommand();
        }
    }

    /**
     * {@inheritDoc}
     **/
     @Override
     public void update(final long elapsedTime) {
         super.update(elapsedTime);
         super.checkPhysicalCollision();
     }

    /**
     * {@inheritDoc}.
     */
    @Override
    public void render(final Graphics2D g) {
        this.gfxBalloomComponent.render(g);
    }

}
