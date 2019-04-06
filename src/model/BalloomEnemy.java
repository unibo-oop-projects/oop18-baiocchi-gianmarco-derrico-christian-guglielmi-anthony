package model;

import java.awt.Graphics2D;

import game.theme.EnemySprites;
import graphics.DynamicEntityGraphicsComponent;
import graphics.GraphicsComponent;
import input.EnemyInputComponent;
import input.IaBalloomComponent;
import utilities.Position;

/**
 * This class models a BalloomEnemy.
 * First type of monster, BalloomEnemy's moves are random and it collides with every block,
 * except with other enemies.
 */

public class BalloomEnemy extends AbstractEntity {

    private static final int MILLISECONDS_BETWEEN_COMMAND = 1000;
    private final EnemyInputComponent iaInputComponent;
    private final GraphicsComponent gfxEnemyComponent;
    private long timer;

    /**
    * Creates Balloom enemy.
    * @param position : balloom enemy initial position.
    * @param solid : says if balloom is solid or not.
    * @param breakable : says if balloom is breakable or not.
    * @param sprites : all Balloom Enemy Sprites.
    */
    public BalloomEnemy(final Position position, final boolean solid, final boolean breakable, final EnemySprites sprites) {
        super(position, solid, breakable);
        this.iaInputComponent = new IaBalloomComponent(this);
        this.gfxEnemyComponent = new DynamicEntityGraphicsComponent(this, sprites);
        this.timer = System.currentTimeMillis();
    }

    /**
    * {@inheritDoc}
    **/
    @Override
    public void update(final long elapsedTime) {
        this.move(elapsedTime);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void processInput() {
        this.clockCommand();
        super.processInput();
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

    private boolean enemyTimerClock(final long time) {
        return System.currentTimeMillis() - time >= MILLISECONDS_BETWEEN_COMMAND;
    }
}
