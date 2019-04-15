package model;

import java.awt.Graphics2D;

import game.theme.EnemySprites;
import graphics.DynamicEntityGraphicsComponent;
import graphics.GraphicsComponent;
import input.EnemyInputComponent;
import input.SmartInputComponent;
import utilities.Position;

/**
 * This class realizes the smartest enemy of the game, it follows the {@link Player}, if there's a path between them.
 */
public class SmartEnemy extends BalloomEnemy {

    private final GraphicsComponent gfxSmartEnemy;
    private final EnemyInputComponent smartInputComponent;

    /**
     * Builds {@code SmartEnemy}.
     * @param position : enemy's {@link Position}.
     * @param breakable : indicates that this enemy can be killed by {@link Bomb}.
     * @param sprites : enemy's {@link EnemySprites}.
     * @param world : {@link World} that contains {@code SmartEnemy}.
     * @param distance distance covered by the enemy in a second.
     */
    public SmartEnemy(final Position position, final Solidity breakable, final EnemySprites sprites, final World world, final double distance) {
        super(position, breakable, sprites, world, distance);
        this.gfxSmartEnemy = new DynamicEntityGraphicsComponent(this, sprites);
        this.smartInputComponent = new SmartInputComponent(this, distance);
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
        this.gfxSmartEnemy.render(g);
    }

}
