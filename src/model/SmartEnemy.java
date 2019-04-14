package model;

import java.awt.Graphics2D;
import java.awt.geom.Rectangle2D;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import game.theme.EnemySprites;
import graphics.DynamicEntityGraphicsComponent;
import graphics.GraphicsComponent;
import input.EnemyInputComponent;
import input.SmartInputComponent;
import physics.DynamicPhysicsComponent;
import physics.DynamicPhysicsComponentImpl;
import utilities.Position;

/**
 * This class realizes the smartest enemy of the game, it follows the {@link Player}, if there's a path between them.
 */
public class SmartEnemy extends AbstractEntity {

    private final GraphicsComponent gfxSmartEnemy;
    private final EnemyInputComponent smartInputComponent;
    private final DynamicPhysicsComponent physicsSmartEnemyComponent;

    /**
     * Builds {@code SmartEnemy}.
     * @param position : enemy's {@link Position}.
     * @param solid : indicates "solidity" of enemies.
     * @param breakable : indicates that this enemy can be killed by {@link Bomb}.
     * @param sprites : enemy's {@link EnemySprites}.
     * @param world : {@link World} that contains {@code SmartEnemy}.
     */
    public SmartEnemy(final Position position, final boolean solid, final boolean breakable, final EnemySprites sprites, final World world) {
        super(position, solid, breakable, world);
        this.gfxSmartEnemy = new DynamicEntityGraphicsComponent(this, sprites);
        this.smartInputComponent = new SmartInputComponent(this);
        this.physicsSmartEnemyComponent = new DynamicPhysicsComponentImpl(this);
    }

    /**
     * {@inheritDoc}.
     */
    @Override
    public void update(final long elapsedTime) {
        this.physicsSmartEnemyComponent.move(elapsedTime);
        this.checkGenericCollision();
        this.checkPlayerCollision();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void processInput() {
        if (this.getPosition().isCentered()) {
            this.smartInputComponent.generateCommand();
            IntStream.range(0, this.smartInputComponent.getCommandQueue().size())
                     .mapToObj(c -> this.smartInputComponent.getCommandQueue().poll())
                     .forEach(command -> command.execute());
        }
    }

    private void checkPlayerCollision() {
        if (this.physicsSmartEnemyComponent.checkGenericCollision(super.getWorld().getPlayer())) {
            super.getWorld().getGameContext().getGameOver();
        }
    }

    private void checkGenericCollision() {
        this.physicsSmartEnemyComponent.checksCollisions(super.getWorld()
                                                              .getAllGameObjects()
                                                              .stream()
                                                              .filter(o -> super.getWorld().getBlocks().contains(o)
                                                                      || super.getWorld().getBombs().contains(o))
                                                              .collect(Collectors.toSet()));
    }

    /**
     * {@inheritDoc}.
     */
    @Override
    public void render(final Graphics2D g) {
        this.gfxSmartEnemy.render(g);
    }

    /**
     * {@inheritDoc}.
     */
    @Override
    public Rectangle2D getBounds() {
        return this.physicsSmartEnemyComponent.getBounds();
    }

}
