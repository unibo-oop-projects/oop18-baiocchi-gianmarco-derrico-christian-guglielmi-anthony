package menu;

import java.net.URL;

import javax.swing.JLabel;

/**
 * 
 *
 */
public abstract class GameLabel extends JLabel {

    /**
     * This abstract class extends {@link JLabel} and should be implemented to standardize
     * the game design. In this specified case, it's a display area for a externally
     * loaded image. For further information see {@link JLabel} super class.
     */
    private static final long serialVersionUID = 1L;
    private static final double GAME_SCALE_IMG = 0.25;

    /**
     * Creates a GameLabel instance with no image and with an empty string for the
     * title.
     */
    public GameLabel() {
        super();
    }

    /**
     * Create a GameLabel instance with ImageIcon loaded from the specified URL and
     * resized by the default game parameter.
     * 
     * @param imgURL a URL pointer to get image "resource".
     */
    public GameLabel(final URL imgURL) {
        this();
        this.setIcon(new GameImgIcon(imgURL, GAME_SCALE_IMG));
    }

    /**
     * Create a GameLabel instance with ImageIcon loaded from the specified URL and
     * resized using a specified real scalar.
     * 
     * @param imgURL a URL pointer to get image "resource".
     * @param scale  real scalar value to resize the image
     */
    public GameLabel(final URL imgURL, final double scale) {
        this();
        this.setIcon(new GameImgIcon(imgURL, scale));
    }
}
