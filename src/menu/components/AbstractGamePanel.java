package menu.components;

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
    private static final Color BACKGROUND = new Color(81, 81, 81);

    /**
     * Creates a new GamePanel with a double buffer, a flow layout and a default background color.
     */
    public AbstractGamePanel() {
        super();
        this.setBackground(BACKGROUND);
    }

    /**
     * Creates a new buffered GamePanel with the specified layout manager.
     * 
     * @param manager the LayoutManager to use
     */
    public AbstractGamePanel(final LayoutManager manager) {
        this();
        super.setLayout(manager);
    }

    /**
     * Creates a new buffered GamePanel with the specified background image.
     * 
     * @param imgURL the URL pointer to get image "resource"
     */
    public AbstractGamePanel(final URL imgURL) {
        this();
        super.add(new GameLabelImpl(imgURL));
    }

    /**
     * Creates a new buffered GamePanel with the specified background image resized using a specified real scalar.
     * 
     * @param imgURL the URL pointer to get image "resource"
     * @param scale the real scalar value to resize the image
     */
    public AbstractGamePanel(final URL imgURL, final double scale) {
        this();
        super.add(new GameLabelImpl(imgURL, scale));
    }

    /**
     * Creates a new buffered GamePanel with the specified layout manager and the specified background image.
     * 
     * @param manager the LayoutManager to use
     * @param imgURL the URL pointer to get image "resource"
     */
    public AbstractGamePanel(final LayoutManager manager, final URL imgURL) {
        this(manager);
        super.add(new GameLabelImpl(imgURL));
    }

    /**
     * Creates a new buffered GamePanel with the specified layout manager and the specified background image resized using a specified real scalar.
     * 
     * @param manager the LayoutManager to use
     * @param imgURL the URL pointer to get image "resource"
     * @param scale the real scalar value to resize the image
     */
    public AbstractGamePanel(final LayoutManager manager, final URL imgURL, final double scale) {
        this(imgURL, scale);
        super.setLayout(manager);
    }
}
