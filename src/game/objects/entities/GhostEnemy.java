package game.objects.entities;

import java.awt.Graphics2D;

import game.graphics.GhostGraphicComponent;
import game.graphics.GraphicsComponent;
import game.input.EnemyInputComponent;
import game.input.RandomInputComponent;
import game.object.Solidity;
import game.theme.EnemySprites;
import game.utilities.Position;
import game.world.World;

/**
 * This class models a BalloomEnemy.
 * First type of monster, BalloomEnemy's moves are random and it collides with every block,
 * except with other enemies.
 */

public class GhostEnemy extends AbstractEnemy {

    private static final double GHOST_TILE_PER_SECOND = 1;
    private final GraphicsComponent gfxEnemyComponent;
    private final EnemyInputComponent randomInputComponent;

    /**
    * Creates {@code GhostEnemy}.
    *
    * @param position : {@code GhostEnemy} {@link Position}.
    * @param breakable : says if {@code GhostEnemy} is breakable or not.
    * @param world : {@link World} that contains {@code GhostEnemy}.
    * @param sprite sprite to draw {@code GhostEnemy}.
    */
    public GhostEnemy(final Position position, final Solidity breakable, final World world, final EnemySprites sprite) {
        super(position, breakable, world);
        this.gfxEnemyComponent = new GhostGraphicComponent(this, sprite);
        this.randomInputComponent = new RandomInputComponent(this, GHOST_TILE_PER_SECOND);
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
     */
    @Override
    public void render(final Graphics2D g) {
        this.gfxEnemyComponent.render(g);
    }

}
