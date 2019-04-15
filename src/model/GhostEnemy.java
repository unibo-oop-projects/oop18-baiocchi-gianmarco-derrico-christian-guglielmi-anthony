package model;

import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;

import game.engine.GameEngineImpl;
import game.theme.EnemySprites;
import graphics.GhostGraphicComponent;
import graphics.GraphicsComponent;
import input.EnemyInputComponent;
import input.IaBalloomComponent;
import physics.DynamicPhysicsComponent;
import physics.DynamicPhysicsComponentImpl;
import utilities.Position;

/**
 * This class models a BalloomEnemy.
 * First type of monster, BalloomEnemy's moves are random and it collides with every block,
 * except with other enemies.
 */

public class GhostEnemy extends AbstractEntity {

    private static final int MILLISECONDS_BETWEEN_COMMAND = 1000;
    private static final int ENEMY_DELAY = GameEngineImpl.FPS / 5 + 1;
    private final EnemyInputComponent iaInputComponent;
    private final GraphicsComponent gfxEnemyComponent;
    private final DynamicPhysicsComponentImpl phyEnemyComponent;
    private long timer;
    private int enemyCollisionDelay;

    /**
    * Creates Balloom enemy.
    * @param position : balloom enemy initial position.
    * @param breakable : says if balloom is breakable or not.
    * @param sprites : all Balloom Enemy Sprites.
    * @param world : {@link World} that contains {@code BalloomEnemy}.
    */
    public GhostEnemy(final Position position, final Solidity breakable, final EnemySprites sprites, final World world) {
        super(position, breakable, world);
        this.iaInputComponent = new IaBalloomComponent(this);
        this.gfxEnemyComponent = new GhostGraphicComponent(this, sprites);
        this.phyEnemyComponent = new DynamicPhysicsComponentImpl(this);
        this.timer = System.currentTimeMillis();
        this.enemyCollisionDelay = 0;
    }

    /**
    * {@inheritDoc}
    **/
    @Override
    public void update(final long elapsedTime) {
        this.phyEnemyComponent.move(elapsedTime);
        this.checkPlayerCollision();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void processInput() {
        this.clockCommand();
        this.iaInputComponent.processInput();
    }

    private void clockCommand() {
        if (this.enemyTimerClock(this.timer) && this.getPosition().isCentered()) {
            this.iaInputComponent.generateCommand();
            this.timer = System.currentTimeMillis();
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void render(final Graphics2D g) {
        this.gfxEnemyComponent.render(g);
    }

    /**
     * {@inheritDoc}.
     */
    @Override
    public Rectangle2D getBounds() {
        return this.phyEnemyComponent.getBounds();
    }

    private boolean enemyTimerClock(final long time) {
        return System.currentTimeMillis() - time >= MILLISECONDS_BETWEEN_COMMAND;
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

}
