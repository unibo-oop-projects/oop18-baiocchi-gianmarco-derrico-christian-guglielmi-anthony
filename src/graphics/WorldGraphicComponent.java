package graphics;

import javax.swing.JPanel;

/**
 * Declares the methods of a world graphic component.
 */
public interface WorldGraphicComponent {

    /**
     * Does the rendering of all objects that are in the world.
     */
    void render();

    /**
     * Gets the info panel.
     * @return a panel of infos
     */
    JPanel getInfoPanel();
}
