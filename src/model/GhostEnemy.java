package model;

import java.awt.Graphics2D;

import game.theme.EnemySprites;
import graphics.GhostGraphicComponent;
import graphics.GraphicsComponent;
import utilities.Position;

/**
 * This class models a BalloomEnemy.
 * First type of monster, BalloomEnemy's moves are random and it collides with every block,
 * except with other enemies.
 */

public class GhostEnemy extends AbstractEnemy {

    private final GraphicsComponent gfxEnemyComponent;

    /**
    * Creates {@code GhostEnemy}.
    * @param position : {@code GhostEnemy} {@link Position}.
    * @param breakable : says if {@code GhostEnemy} is breakable or not.
    * @param world : {@link World} that contains {@code GhostEnemy}.
    * @param distance distance covered by {@code GhostEnemy} in a second.
    * @param sprite sprite to draw {@code GhostEnemy}.
    */
    public GhostEnemy(final Position position, final Solidity breakable, final World world, final double distance, final EnemySprites sprite) {
        super(position, breakable, world, distance, sprite);
        this.gfxEnemyComponent = new GhostGraphicComponent(this, sprite);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void render(final Graphics2D g) {
        this.gfxEnemyComponent.render(g);
    }

}
