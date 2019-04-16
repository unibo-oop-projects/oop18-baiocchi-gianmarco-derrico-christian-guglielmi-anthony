package graphics;

import javax.swing.JPanel;

/**
 * This interface declares the methods of a world graphic component.
 */
public interface WorldGraphicComponent {

    /**
     * Renders all objects that are in the world.
     */
    void render();

    /**
     * Gets the info panel.
     * @return a panel of info
     */
    JPanel getInfoPanel();
}
