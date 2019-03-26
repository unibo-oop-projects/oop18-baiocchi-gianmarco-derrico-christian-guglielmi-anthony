package graphics;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;

import game.theme.DoorSprite;
import model.Door;
import utilities.Position;

/**
 * This class represents the door's graphic.
 */
public class DoorGraphicComponent implements GraphicsComponent {

    private final Door door;
    private DoorSprite doorSprite;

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
            g.drawImage(this.doorSprite.getOpenDoor().getBufferedImage(),
                    AffineTransform.getTranslateInstance(this.door.getPosition().getX(), this.door.getPosition().getY()),
                    null);
        } else {
            g.drawImage(this.doorSprite.getClosedDoor().getBufferedImage(),
                    AffineTransform.getTranslateInstance(this.door.getPosition().getX(), this.door.getPosition().getY()),
                    null);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void loadSprites(final SpriteSheet sheet) {
        this.doorSprite = new DoorSprite(sheet);
    }

}
