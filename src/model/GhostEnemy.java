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
    * Creates Balloom enemy.
    * @param position : balloom enemy initial position.
    * @param breakable : says if balloom is breakable or not.
    * @param sprites : all Balloom Enemy Sprites.
    * @param world : {@link World} that contains {@code BalloomEnemy}.
    * @param distance distance covered by the enemy.
    */
    public GhostEnemy(final Position position, final Solidity breakable, final EnemySprites sprites, final World world, final double distance) {
        super(position, breakable, world, distance);
        this.gfxEnemyComponent = new GhostGraphicComponent(this, sprites);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void render(final Graphics2D g) {
        this.gfxEnemyComponent.render(g);
    }

}
