package graphics;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;

import model.GameObject;

/**
 * This class represents the graphic of a block.
 */
public class StillObjectGraphicComponent implements GraphicsComponent {

    private final Sprite sprite;
    private final GameObject object;

    /**
     * Constructor.
     * @param sprite : block's sprite
     * @param object reference
     */
    public StillObjectGraphicComponent(final GameObject object, final Sprite sprite) {
        this.sprite = sprite;
        this.object = object;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void render(final Graphics2D g) {
        g.drawImage(this.sprite.getBufferedImage(),
                AffineTransform.getTranslateInstance(this.object.getPosition().getX(),
                                                     this.object.getPosition().getY()), null);
    }
}
