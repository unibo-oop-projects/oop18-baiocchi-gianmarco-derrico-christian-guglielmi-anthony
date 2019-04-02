package graphics;

import java.awt.Graphics2D;

/**
 * It models the graphic component for any GameObject.
 */
public interface GraphicsComponent {

    /**
     * Render method for any component.
     * @param g : graphics to draw.
     */
    void render(Graphics2D g);
}
