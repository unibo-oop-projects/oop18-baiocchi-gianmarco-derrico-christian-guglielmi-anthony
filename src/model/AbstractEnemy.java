package model;

import java.awt.geom.Rectangle2D;
import java.util.stream.Collectors;

import game.engine.GameEngineImpl;
import physics.DynamicPhysicsComponent;
import physics.DynamicPhysicsComponentImpl;
import utilities.Position;

/**
 * This class models a first implementation of an Enemy.
 */
public abstract class AbstractEnemy extends AbstractEntity {

    private static final int MILLISECONDS_BETWEEN_COMMAND = 500;
    private final DynamicPhysicsComponent phyEnemyComponent;
    private static final int ENEMY_DELAY = GameEngineImpl.FPS / 5 + 1;
    private int enemyCollisionDelay;
    private long timer;

    /**
     * Builds an entity.
     * @param position {@link Position} of the enemy.
     * @param breakable {@link Solidity} of the enemy.
     * @param world {@link World} where enemy is placed on.
     */
    public AbstractEnemy(final Position position, final Solidity breakable, final World world) {
        super(position, breakable, world);
        this.phyEnemyComponent = new DynamicPhysicsComponentImpl(this);
    }

    /**
     * {@inheritDoc}.
     */
    @Override
    public void update(final long elapsedTime) {
        this.timer += elapsedTime;
        this.phyEnemyComponent.move(elapsedTime);
        this.checkPlayerCollision();
    }

    private void checkPlayerCollision() {
        if (this.phyEnemyComponent.checkGenericCollision(super.getWorld().getPlayer())) {
            this.enemyCollisionDelay++;
        } else if (this.enemyCollisionDelay > 0) {
            this.enemyCollisionDelay = 0;
        }
        if (this.enemyCollisionDelay >= ENEMY_DELAY) {
            super.getWorld().getGameContext().requestGameOverState();
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public DynamicPhysicsComponent getPhysics() {
        return this.phyEnemyComponent;
    }

    /**
     * Checks if it's time for a new Command.
     *
     * @return true if timer is clocked, otherwise false
     */
    protected final boolean clockCommand() {
        return (this.enemyTimerClock(this.timer) && this.isInTileCenter());
    }

    /**
     * Checks if it's time for a new Command.
     *
     * @param time controlled time-lapse.
     * @return true if timer is clocked out, otherwise false
     */
    protected final boolean enemyTimerClock(final long time) {
        final boolean condition = time >= MILLISECONDS_BETWEEN_COMMAND;
        if (condition) {
            this.timer = 0;
        }
        return condition;
    }

    /**
     * Checks if enemy is placed in the center of a tile.
     *
     * @return true if enemy is in the center of a tile, otherwise false.
     */
    protected final boolean isInTileCenter() {
        return this.getPosition().isCentered();
    }

    /**
     * Checks physical collision of the enemy.
     */
    protected final void checkPhysicalCollision() {
        this.phyEnemyComponent.checksCollisions(super.getWorld()
                                                          .getAllGameObjects()
                                                          .stream()
                                                          .filter(o -> this.getWorld().getBlocks().contains(o))
                                                          .collect(Collectors.toSet()));
        this.phyEnemyComponent.checkBombCollisions();
    }

    /**
     * {@inheritDoc}.
     */
    @Override
    public Rectangle2D getBounds() {
        return this.phyEnemyComponent.getBounds();
    }

}
