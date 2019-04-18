package menu.frame;

import java.awt.Component;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.LayoutManager;

import javax.swing.JPanel;

/**
 * This class extends {@link AbstractGameFrame}, and should be implemented to
 * standardize the game design. This class allows easy management of the common
 * basic settings of the game frame.
 */
public class GameFrameImpl extends AbstractGameFrame {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    /**
     * Creates a {@code GameFrameImpl} with default settings.
     */
    public GameFrameImpl() {
        super();
    }

    /**
     * Creates a {@code GameFrameImpl} with default settings and
     * {@link LayoutManager}.
     * 
     * @param manager the {@link LayoutManager}
     */
    public GameFrameImpl(final LayoutManager manager) {
        super(manager);
    }

    /**
     * It draws a {@link Component} in a {@link JPanel} with {@link GridBagLayout}
     * manager, specifying the distance that be implemented to setting same external
     * distance out of all {@link Component} borders. This method set the panel with
     * {@link GridBagLayout} manager.
     * 
     * @param panel the {@link JPanel} where to be insert the component
     * @param component the {@link Component} to be insert in the panel
     * @param distance the distance from external borders
     */
    protected void drawComponentInPanel(final JPanel panel, final Component component, final int distance) {
        final GridBagConstraints cnst = new GridBagConstraints();
        cnst.insets = new Insets(distance, distance, distance, distance);
        panel.setLayout(new GridBagLayout());
        panel.add(component, cnst);
    }

}
