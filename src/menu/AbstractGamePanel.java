package menu;

import java.awt.Color;
import java.awt.LayoutManager;
import java.net.URL;

import javax.swing.JPanel;

/**
 * This abstract class extends {@link JPanel}, and must be implemented to
 * standardize the game design. This class allows easy management of the common
 * basic settings of the game panel. For further information see {@link JPanel} super class.
 *
 */
public abstract class AbstractGamePanel extends JPanel {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private static final Color GREY = new Color(81, 81, 81);

    /**
     * Creates a new GamePanel with a double buffer, a flow layout and a default background color.
     */
    public AbstractGamePanel() {
        super();
        this.setBackground(GREY);
    }

    /**
     * Create a new buffered GamePanel with the specified layout manager.
     * 
     * @param layoutManager the LayoutManager to use
     */
    public AbstractGamePanel(final LayoutManager layoutManager) {
        this();
        super.setLayout(layoutManager);
    }

    /**
     * Creates a new buffered GamePanel with the specified background image.
     * 
     * @param imgURL a URL pointer to get image "resource"
     */
    public AbstractGamePanel(final URL imgURL) {
        this();
        super.add(new GameLabelImpl(imgURL));
    }

    /**
     * Create a new buffered GamePanel with the specified layout manager and the specified background image.
     * 
     * @param layoutManager the LayoutManager to use
     * @param imgURL a URL pointer to get image "resource"
     */
    public AbstractGamePanel(final LayoutManager layoutManager, final URL imgURL) {
        this(layoutManager);
        super.add(new GameLabelImpl(imgURL));
    }
}
