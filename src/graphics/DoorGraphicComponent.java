package graphics;

import java.awt.Graphics2D;

import model.Door;
import utilities.Position;

/**
 * This class represents the door's graphic.
 */
public class DoorGraphicComponent implements GraphicsComponent {

    private static final int OPENED_DOOR_X = 6;
    private static final int OPENED_DOOR_Y = 1;
    private static final int CLOSED_DOOR_X = 5;
    private static final int CLOSED_DOOR_Y = 1;
    private final Door door;
    private Sprite spriteOpenedDoor;
    private Sprite spriteClosedDoor;

    /**
     * Constructor.
     * @param door : the logic of the door
     */
    public DoorGraphicComponent(final Door door) {
        this.door = door;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void render(final Graphics2D g, final Position position) {
        if (this.door.isOpen()) {
            g.drawImage(this.spriteOpenedDoor.getBufferedImage(), this.door.getPosition().getX(), 
                    this.door.getPosition().getY(), SpriteSheet.SPRITE_SIZE_IN_GAME, 
                    SpriteSheet.SPRITE_SIZE_IN_GAME, null);
        } else {
            g.drawImage(this.spriteClosedDoor.getBufferedImage(), this.door.getPosition().getX(), 
                    this.door.getPosition().getY(), SpriteSheet.SPRITE_SIZE_IN_GAME, 
                    SpriteSheet.SPRITE_SIZE_IN_GAME, null);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void loadSprites(final SpriteSheet sheet) {
        this.spriteOpenedDoor = new Sprite(sheet, OPENED_DOOR_X, OPENED_DOOR_Y);
        this.spriteClosedDoor = new Sprite(sheet, CLOSED_DOOR_X, CLOSED_DOOR_Y);
    }

}
