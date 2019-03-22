package menu;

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
     * Creates a new GamePanel with a double buffer, a flow layout and a default
     * background color.
     */
    public GamePanelImpl() {
        super();
    }

    /**
     * Create a new buffered GamePanel with the specified layout manager.
     * 
     * @param layoutManager the LayoutManager to use
     */
    public GamePanelImpl(final LayoutManager layoutManager) {
        super(layoutManager);
    }

    /**
     * Creates a new buffered GamePanel with the specified background image.
     * 
     * @param imgURL a URL pointer to get image "resource"
     */
    public GamePanelImpl(final URL imgURL) {
        super(imgURL);
    }

    /**
     * Create a new buffered GamePanel with the specified layout manager and the
     * specified background image.
     * 
     * @param layoutManager the LayoutManager to use
     * @param imgURL        a URL pointer to get image "resource"
     */
    public GamePanelImpl(final LayoutManager layoutManager, final URL imgURL) {
        super(layoutManager, imgURL);
    }
}
