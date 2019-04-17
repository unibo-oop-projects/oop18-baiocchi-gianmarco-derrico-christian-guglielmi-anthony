package menu.frame;

import java.awt.Component;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.util.stream.IntStream;

import javax.swing.JPanel;

import menu.frame.components.GamePanelImpl;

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
     * Creates a {@code GameFrameImpl} with default settings and {@link LayoutManager}.
     * 
     * @param manager the {@link LayoutManager}
     */
    public GameFrameImpl(final LayoutManager manager) {
        super(manager);
    }

    /**
     * It draws a {@link Component} in a {@link GamePanelImpl} with
     * {@link GridBagLayout} manager specifying a distance that be implemented to
     * setting same external distance out of all {@link Component} borders.
     * 
     * @param component the {@link Component} to be insert in the panel
     * @param distance  the distance from external borders
     * @return the {@link GamePanelImpl} with {@link Component}
     */
    protected JPanel drawComponentInGridBagPanel(final Component component, final int distance) {
        final GridBagConstraints cnst = new GridBagConstraints();
        cnst.insets = new Insets(distance, distance, distance, distance);
        return IntStream.range(0, 1).mapToObj(p -> new GamePanelImpl(new GridBagLayout()))
                .peek(p -> p.add(component, cnst)).findFirst().get();
    }

}
