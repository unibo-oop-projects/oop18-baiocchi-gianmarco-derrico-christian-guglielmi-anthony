package model;

import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.util.stream.Collectors;

import game.engine.GameEngineImpl;
import game.theme.EnemySprites;
import graphics.DynamicEntityGraphicsComponent;
import graphics.GraphicsComponent;
import input.EnemyInputComponent;
import input.IaBalloomComponent;
import physics.DynamicPhysicsComponent;
import physics.DynamicPhysicsComponentImpl;
import utilities.Position;

/**
 * This class models a first implementation of an Enemy.
 */
public abstract class AbstractEnemy extends AbstractEntity {

    private static final int MILLISECONDS_BETWEEN_COMMAND = 1500;
    private final DynamicPhysicsComponent phyEnemyComponent;
    private final EnemyInputComponent inputComponent;
    private final GraphicsComponent gfxEnemy;
    private static final int ENEMY_DELAY = GameEngineImpl.FPS / 5 + 1;
    private int enemyCollisionDelay;
    private long timer;

    /**
     * Builds an entity.
     * @param position {@link Position} of the enemy.
     * @param breakable {@link Solidity} of the enemy.
     * @param world {@link World} where enemy is placed on.
     * @param distance distance covered by the enemy in a second.
     * @param sprites sprite to draw the Enemy.
     */
    public AbstractEnemy(final Position position, final Solidity breakable, final World world, final double distance, final EnemySprites sprites) {
        super(position, breakable, world);
        this.phyEnemyComponent = new DynamicPhysicsComponentImpl(this);
        this.inputComponent = new IaBalloomComponent(this, distance);
        this.gfxEnemy = new DynamicEntityGraphicsComponent(this, sprites);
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
    public void processInput() {
        this.generateCommand();
        this.inputComponent.processInput();
    }

    private void generateCommand() {
        if (this.clockCommand()) {
            this.inputComponent.generateCommand();
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public DynamicPhysicsComponent getPhysics() {
        return this.phyEnemyComponent;
    }

    private boolean clockCommand() {
        return (this.enemyTimerClock(this.timer) && this.isInTileCenter());
    }

    private boolean enemyTimerClock(final long time) {
        final boolean condition = time >= MILLISECONDS_BETWEEN_COMMAND;
        if (condition) {
            this.timer = 0;
        }
        return condition;
    }

    /**
     * {@inheritDoc}.
     */
    @Override
    public void render(final Graphics2D g) {
        this.gfxEnemy.render(g);
    }

    /**
     * Checks if enemy is placed in the center of a tile.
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
