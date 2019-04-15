package model;

import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.util.Optional;
import java.util.stream.Collectors;

import game.engine.GameEngineImpl;
import game.theme.PlayerSprites;
import graphics.DynamicEntityGraphicsComponent;
import graphics.GraphicsComponent;
import input.PlayerInputComponent;
import input.PlayerInputComponentImpl;
import physics.DynamicPhysicsComponent;
import physics.DynamicPhysicsComponentImpl;
import utilities.Position;

/**
 * This class represents the player, with its components.
 */
public class Player extends AbstractEntity {

    private static final int DOOR_DELAY = GameEngineImpl.FPS / 3;

    private final PlayerInputComponent input;
    private final GraphicsComponent gfx;
    private final DynamicPhysicsComponent physics;
    private Optional<PickableObject> key;
    private final Door door;
    private int doorDelay;
    private boolean isOnBomb;
    private int droppedBombs;

    /**
     * Constructor.
     * @param position : set player position
     * @param breakable : set if it's breakable or not
     * @param sprites : object that contains every player's sprite
     * @param world : world reference
     */
    public Player(final Position position, final boolean breakable, final PlayerSprites sprites, final World world) {
        super(position, breakable, world);
        this.input = new PlayerInputComponentImpl(this);
        this.gfx = new DynamicEntityGraphicsComponent(this, sprites);
        this.physics = new DynamicPhysicsComponentImpl(this);
        this.key = world.getKey();
        this.door = world.getDoor();
        this.doorDelay = 0;
        this.isOnBomb = false;
        this.droppedBombs = 0;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void update(final long elapsedTime) {
        this.physics.move(elapsedTime);
        this.physics.checksCollisions(super.getWorld().getBlocks());
        this.checkKey();
        this.checkWinGame();
        this.checkBombCollisions();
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
     * {@inheritDoc}.
     */
    @Override
    public Rectangle2D getBounds() {
        return this.physics.getBounds();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void processInput() {
        this.input.processInput();
    }

    private void checkKey() {
        if (this.key.isPresent() && this.physics.checkGenericCollision(this.key.get())) {
            this.door.open();
            this.getWorld().removeObject(this.key.get());
            this.key = Optional.empty();
        }
    }

    private void checkReleaseBomb() {
        if (this.getWorld().getBombs().stream().filter(a -> this.physics.checkGenericCollision(a)).count() == 0) {
            this.isOnBomb = true;
        }
    }

    private void checkBombCollisions() {
//        if (this.getWorld().getBombs().size() == 0
//            || this.droppedBombs < this.getWorld().getBombs().size()) {
//            this.isOnBomb = false;
//        }
        if (this.getWorld().getBombs().stream()
                                      .map(m -> m.getPosition())
                                      .anyMatch(p -> p.equals(this.getPosition()))) {
            this.isOnBomb = false;
        }
        if (this.isOnBomb) {
            this.physics.checksCollisions(this.getWorld().getBombs().stream().collect(Collectors.toSet()));
        }
        this.updateDropped();
        this.checkReleaseBomb();
    }

    private void updateDropped() {
        this.droppedBombs = this.getWorld().getBombs().size();
    }

    private void checkWinGame() {
        if (this.door.isOpen() && this.physics.checkGenericCollision(door)) {
            this.doorDelay++;
        } else if (this.doorDelay > 0) {
            this.doorDelay = 0;
        }
        if (this.doorDelay >= DOOR_DELAY) {
            this.getWorld().getGameContext().requestWinningState();
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public DynamicPhysicsComponent getPhysics() {
        return this.physics;
    }

}
