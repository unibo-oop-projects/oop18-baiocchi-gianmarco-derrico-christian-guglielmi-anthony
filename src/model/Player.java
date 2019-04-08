package model;

import java.awt.Graphics2D;

import game.theme.PlayerSprites;
import graphics.DynamicEntityGraphicsComponent;
import graphics.GraphicsComponent;
import input.PlayerInputComponent;
import physics.PlayerPhysicsComponent;
import utilities.Position;

/**
 * This class represents the player, with its components.
 */
public class Player extends AbstractEntity {

    private final PlayerInputComponent input;
    private final GraphicsComponent gfx;
    private final PlayerPhysicsComponent physics;
    private final World world;

    /**
     * Constructor.
     * @param position : set player position
     * @param solid : set if it's solid or not
     * @param breakable : set if it's breakable or not
     * @param sprites : object that contains every player's srptie
     * @param world : world reference
     */
    public Player(final Position position, final boolean solid, final boolean breakable, final PlayerSprites sprites, final World world) {
        super(position, solid, breakable);
        this.input = new PlayerInputComponent(this);
        this.gfx = new DynamicEntityGraphicsComponent(this, sprites);
        this.physics = new PlayerPhysicsComponent(this);
        this.world = world;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void update(final long elapsedTime) {
        this.move(elapsedTime);
        this.physics.checkWallsCollisions(this.world.getBlocks());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void render(final Graphics2D g) {
        this.gfx.render(g);
    }

    /**
     * @return player input component
     */
    public PlayerInputComponent getInput() {
        return this.input;
    }

    /**
     * Gets the world reference.
     * @return world reference
     */
    public World getWorld() {
        return this.world;
    }
}
