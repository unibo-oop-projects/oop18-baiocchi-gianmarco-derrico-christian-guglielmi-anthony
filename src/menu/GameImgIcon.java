package menu;

import java.awt.Image;
import java.net.URL;

import javax.swing.ImageIcon;

/**
 * An extension of the {@link ImageIcon} class that paints Icons from Images
 * scaled by an real scalar. Images that are created from a URL or filename. For
 * further information and examples see {@link ImageIcon} super class.
 *
 */
public class GameImgIcon extends ImageIcon {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    /**
     * Creates a scaled ImageIcon from the specified URL and using a specified real scalar.
     * 
     * @param imgURL A URL pointer to get image "resource".
     * @param scale  Real scalar value to resize the image
     */
    public GameImgIcon(final URL imgURL, final double scale) {
        super(imgURL);
        this.scaleGameImageIcon(scale);
    }

    /**
     * Creates a scaled ImageIcon from the specified file and using a specified real scalar.
     * 
     * @param filename image file name to be load.
     * @param scale    real scalar value to resize the image
     */
    public GameImgIcon(final String filename, final double scale) {
        super(filename);
        this.scaleGameImageIcon(scale);
    }

    private void scaleGameImageIcon(final double scale) {
        this.setImage(getImage().getScaledInstance((int) (getIconWidth() * scale), (int) (getIconHeight() * scale),
                Image.SCALE_DEFAULT));
    }
}
