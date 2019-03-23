package menu.components;

import java.net.URL;

/**
 * This abstract class extends {@link AbstractGameLabel} and should be implemented to standardize
 * the game design. In this specified case, it's a display area for a externally
 * loaded image. For further information see {@link JLabel} super class.
 */
public class GameLabelImpl extends AbstractGameLabel {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    /**
     * Creates a GameLabelImpl with no image and with an empty string for the
     * title.
     */
    public GameLabelImpl() {
        super();
    }

    /**
     * Creates a GameLabelImpl with ImageIcon loaded from the specified URL and
     * resized by the default game parameter.
     * 
     * @param imgURL the URL pointer to get image "resource".
     */
    public GameLabelImpl(final URL imgURL) {
        super(imgURL);
    }

    /**
     * Creates a GameLabel with ImageIcon loaded from the specified URL and
     * resized using a specified real scalar.
     * 
     * @param imgURL the URL pointer to get image "resource".
     * @param scale  the real scalar value to resize the image
     */
    public GameLabelImpl(final URL imgURL, final double scale) {
        super(imgURL, scale);
    }
}
