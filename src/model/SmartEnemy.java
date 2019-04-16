package model;

import game.theme.EnemySprites;
import input.EnemyInputComponent;
import input.SmartInputComponent;
import utilities.Position;

/**
 * This class realizes the smartest enemy of the game, it follows the {@link Player}, if there's a path between them.
 */
public class SmartEnemy extends AbstractEnemy {

    private final EnemyInputComponent smartInputComponent;

    /**
     * Builds {@code SmartEnemy}.
     * @param position : enemy's {@link Position}.
     * @param breakable : indicates that this enemy can be killed by {@link Bomb}.
     * @param world : {@link World} that contains {@code SmartEnemy}.
     * @param distance distance covered by the enemy in a second.
     * @param sprite sprite to draw {@code SmartEnemy}.
     */
    public SmartEnemy(final Position position, final Solidity breakable, final World world, final double distance, final EnemySprites sprite) {
        super(position, breakable, world, distance, sprite);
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

}
