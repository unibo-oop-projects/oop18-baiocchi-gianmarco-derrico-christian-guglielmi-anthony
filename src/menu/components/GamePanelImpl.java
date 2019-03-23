package menu.components;

import java.awt.LayoutManager;
import java.net.URL;

/**
 * This class extends {@link AbstractGamePanel}, and must be implemented to
 * standardize the game design. This class allows easy management of the common
 * basic settings of the game panel. For further information see {@link JPanel} super class.
 *
 */
public class GamePanelImpl extends AbstractGamePanel {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    /**
     * Creates a new GamePanel with a double buffer, a flow layout and a default background color.
     */
    public GamePanelImpl() {
        super();
    }

    /**
     * Creates a new buffered GamePanel with the specified layout manager.
     * 
     * @param manager the LayoutManager to use
     */
    public GamePanelImpl(final LayoutManager manager) {
        super(manager);
    }

    /**
     * Creates a new buffered GamePanel with the specified background image.
     * 
     * @param imgURL the URL pointer to get image "resource"
     */
    public GamePanelImpl(final URL imgURL) {
        super(imgURL);
    }

    /**
     * Creates a new buffered GamePanel with the specified background image resized using a specified real scalar.
     * 
     * @param imgURL the URL pointer to get image "resource"
     * @param scale the real scalar value to resize the image
     */
    public GamePanelImpl(final URL imgURL, final double scale) {
        super(imgURL, scale);
    }

    /**
     * Creates a new buffered GamePanel with the specified layout manager and the specified background image.
     * 
     * @param manager the LayoutManager to use
     * @param imgURL the URL pointer to get image "resource"
     */
    public GamePanelImpl(final LayoutManager manager, final URL imgURL) {
        super(manager, imgURL);
    }

    /**
     * Creates a new buffered GamePanel with the specified layout manager and the specified background image resized using a specified real scalar.
     * 
     * @param manager the LayoutManager to use
     * @param imgURL the URL pointer to get image "resource"
     * @param scale the real scalar value to resize the image
     */
    public GamePanelImpl(final LayoutManager manager, final URL imgURL, final double scale) {
        super(manager, imgURL, scale);
    }
}
