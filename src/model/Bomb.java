package model;

import java.awt.Graphics2D;

import game.theme.BombSprites;
import graphics.FlameBombGraphicsComponent;
import graphics.GraphicsComponent;
import physics.BombPhysicsComponent;
import sounds.Sound;
import utilities.Position;

/**
 * This class represents the bomb, with its components.
 */
public class Bomb extends AbstractStillObject implements AliveObject {

    private static final int BOMB_LIFE_TIME = 3500;

    private final GraphicsComponent graphicComponent;
    private final BombPhysicsComponent physicsComponent;
    private final World world;
    private final long creationTime;
    private final Sound explosionSound;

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
        this.creationTime = System.currentTimeMillis();
        this.explosionSound = this.world.getTheme().getSounds().getExplosionSound();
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
        final long actualTime = System.currentTimeMillis();
        if (actualTime - this.creationTime >= BOMB_LIFE_TIME) {
            this.physicsComponent.explosion(world);
            this.explosionSound.play();
        }
    }

    /**
     * Getter to World.
     *
     * @return the world
     */
    public World getWorld() {
        return this.world;
    }

    /**
     * 
     * 
     * @return the physicsComponent
     */
    public BombPhysicsComponent getPhysicsComponent() {
        return physicsComponent;
    }
}
