package menu.components;

import java.awt.Component;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.LayoutManager;

import javax.swing.JPanel;

/**
 * This class extends {@link AbstractGameFrame}, and must be implemented to
 * standardize the game design. This class allows easy management of the common
 * basic settings of the game frame. For further information see {@link JFrame}
 * super class.
 */
public class GameFrameImpl extends AbstractGameFrame {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    /**
     * Creates a new game frame with default settings.
     */
    public GameFrameImpl() {
        super();
    }

    /**
     * Creates a new game frame with default settings and layout manager.
     * 
     * @param manager the LayoutManager
     */
    public GameFrameImpl(final LayoutManager manager) {
        super(manager);
    }

    /**
     * Draw a component in a panel (with the GridBagConstraints Layout) specifying a
     * distance that be implemented to setting same external distance out of all
     * component borders.
     * 
     * @param panel     the panel where to be insert the component.
     * @param component the component to be insert in the panel.
     * @param distance  the distance from external borders.
     */
    protected void drawComponentInPanel(final JPanel panel, final Component component, final int distance) {
        final GridBagConstraints cnst = new GridBagConstraints();
        cnst.insets = new Insets(distance, distance, distance, distance);
        panel.add(component, cnst);
    }
}
