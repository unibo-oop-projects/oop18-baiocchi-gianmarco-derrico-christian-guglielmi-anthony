package model;

import java.awt.Graphics2D;

import game.theme.FlameSprites;
import graphics.FlameBombGraphicsComponent;
import graphics.GraphicsComponent;
import physics.FlamePhysicsComponent;
import utilities.Position;

/**
 * This class represents the flame, with its components.
 */
public class Flame extends AbstractStillObject implements AliveObject {

    private static final int FLAME_LIFE_TIME = 200;

    private final GraphicsComponent graphicComponent;
    private final FlamePhysicsComponent physicsComponent;
    private final Bomb bomb;
    private final long creationTime;

    /**
     * Creates the flame entity.
     *
     * @param position    the flame position.
     * @param flameSprite the flame sprite.
     * @param bomb the game world.
     */
    public Flame(final Position position, final FlameSprites flameSprite, final Bomb bomb) {
        super(false, false, position);
        this.graphicComponent = new FlameBombGraphicsComponent(flameSprite, this);
        this.physicsComponent = new FlamePhysicsComponent(this);
        this.bomb = bomb;
        this.creationTime = System.currentTimeMillis();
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
        final World world = this.bomb.getWorld();
        final long actualTime = System.currentTimeMillis();
        if (actualTime - this.creationTime >= FLAME_LIFE_TIME) {
            this.physicsComponent.checksCollisions(world.getAllGameObjects());
            world.removeObject(this);
        }
    }

    /**
     * @return the bomb
     */
    public Bomb getBomb() {
        return bomb;
    }
}
