package menu.components;

import java.awt.Dimension;
import java.awt.Image;
import java.awt.Toolkit;
import java.net.URL;

import javax.swing.ImageIcon;

/**
 * An extension of the {@link ImageIcon} class that paints Icons from Images
 * scaled by an real scalar. Images that are created from a URL or filename. For
 * further information see {@link ImageIcon} super class.
 *
 */
public class GameImgIcon extends ImageIcon {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private static final Dimension SCREEN_SIZE = Toolkit.getDefaultToolkit().getScreenSize();

    /**
     * Creates a scaled ImageIcon from the specified URL and using a specified real
     * scalar.
     * 
     * @param imgURL the URL pointer to get image "resource".
     * @param scale  the real scalar value to resize the image
     */
    public GameImgIcon(final URL imgURL, final double scale) {
        super(imgURL);
        this.scaleGameImageIcon(scale);
    }

    /**
     * Creates a scaled ImageIcon from the specified file and using a specified real
     * scalar in ratio from main monitor.
     * 
     * @param filename the image file name to be load.
     * @param scale    the real scalar value to resize the image
     */
    public GameImgIcon(final String filename, final double scale) {
        super(filename);
        this.scaleGameImageIcon(scale);
    }

    private void scaleGameImageIcon(final double scale) {
        final double screenScale = getScreenAndImageRatio() * scale;
        this.setImage(getImage().getScaledInstance((int) (getIconWidth() * screenScale),
                (int) (getIconHeight() * screenScale), Image.SCALE_DEFAULT));
    }

    private double getScreenAndImageRatio() {
        return (SCREEN_SIZE.getHeight() / getIconHeight());
    }
}
