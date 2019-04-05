package model;

import java.awt.Graphics2D;

import game.theme.FlameSprites;
import graphics.FlameBombGraphicsComponent;
import graphics.GraphicsComponent;
import utilities.Position;

/**
 * This class represents the flame, with its components.
 */
public class Flame extends AbstractStillObject implements AliveObject {

    private static final int FLAME_LIFE_TIME = 500;
    private static final int END_TIME = 0;

    private final GraphicsComponent graphicComponent;
    private long timer;


    /**
     * Creates the flame entity.
     *
     * @param position the flame position.
     * @param flameSprite the flame sprite.
     */
    public Flame(final Position position, final FlameSprites flameSprite) {
        super(false, false, position);
        this.graphicComponent = new FlameBombGraphicsComponent(flameSprite, this);
        this.timer = FLAME_LIFE_TIME;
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
            System.out.println();
        }
    }
}
