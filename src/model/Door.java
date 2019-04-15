package model;

import java.awt.Graphics2D;

import game.theme.DoorSprite;
import graphics.DoorGraphicComponent;
import graphics.GraphicsComponent;
import sounds.Sound;
import utilities.Position;

/**
 * This class manage a simple door.
 */
public class Door extends AbstractStillObject {

    private boolean unlocked;
    private final GraphicsComponent graphicComponent;
    private final Sound openDoorSound;

    /**
     * Constructor.
     * @param position : door's position
     * @param doorSprite : door's sprites
     * @param openDoorSound : opening door sound
     */
    public Door(final Position position, final DoorSprite doorSprite, final Sound openDoorSound) {
        super(Solidity.UNBREAKABLE, position);
        this.unlocked = false;
        this.graphicComponent = new DoorGraphicComponent(this, doorSprite);
        this.openDoorSound = openDoorSound;
    }

    /**
     * The door will be opened.
     */
    public void open() {
        this.unlocked = true;
        this.openDoorSound.play();
    }

    /**
     * The door will be closed.
     */
    public void close() {
        this.unlocked = false;
    }

    /**
     * Getter for the field open.
     * @return true if the door is open, otherwise false
     */
    public boolean isOpen() {
        return this.unlocked;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void render(final Graphics2D g) {
        this.graphicComponent.render(g);
    }

}
