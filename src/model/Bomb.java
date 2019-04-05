package model;

import java.awt.Graphics2D;

import game.theme.BombSprites;
import graphics.FlameBombGraphicsComponent;
import graphics.GraphicsComponent;
import physics.AbstractPhysicsComponent;
import physics.BombPhysicsComponent;
import utilities.Position;

/**
 * This class represents the bomb, with its components.
 */
public class Bomb extends AbstractStillObject implements AliveObject {

    private static final int BOMB_LIFE_TIME = 3500;
    private static final int END_TIME = 0;

    private final GraphicsComponent graphicComponent;
    private final AbstractPhysicsComponent physicsComponent;
    private final World world;
    private long timer;

    /**
     * Creates the bomb entity.
     *
     * @param position   the bomb position.
     * @param bombSprite the bomb sprite.
     * @param world the game world.
     */
    public Bomb(final Position position, final BombSprites bombSprite, final World world) {
        super(true, true, position);
        this.graphicComponent = new FlameBombGraphicsComponent(bombSprite, this);
        this.physicsComponent = new BombPhysicsComponent(this);
        this.world = world;
        this.timer = BOMB_LIFE_TIME;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void render(final Graphics2D g) {
        this.graphicComponent.render(g);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void update(final long elapsedTime) {
        this.timer = this.timer - elapsedTime;
        if (this.timer <= END_TIME) {
            ((BombPhysicsComponent) this.physicsComponent).explosion(world);
        }
    }
}
