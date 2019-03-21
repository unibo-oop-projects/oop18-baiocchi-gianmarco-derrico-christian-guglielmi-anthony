/**
 * 
 */
package menu;

import java.awt.Dimension;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;
import java.util.Optional;

import javax.imageio.ImageIO;
import javax.swing.JFrame;

/**
 * This abstract class extends {@link JFrame}, and must be implemented to
 * standardize the game design. This class allows easy management of the common
 * basic settings of the game frame. For further information see {@link JFrame} super class.
 */
public abstract class GameFrame extends JFrame {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private static final URL IMG_URL_ICON = ClassLoader.getSystemResource("Icon.png");
    private static final Dimension SCREEN_SIZE = Toolkit.getDefaultToolkit().getScreenSize();
    private static final double SCALE = 2;
    private final int screenWidth;
    private final int screenHeight;

    /**
     * Constructs a new game frame with default settings.
     */
    public GameFrame() {
        super();
        this.screenWidth = (int) (SCREEN_SIZE.getWidth() / SCALE);
        this.screenHeight = (int) (SCREEN_SIZE.getHeight() / SCALE);
        this.setIconImage(loadImage(IMG_URL_ICON));
        this.setSize(this.screenWidth, this.screenHeight);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setLocationByPlatform(true);
    }

    private Image loadImage(final URL imgURL) {
        Optional<BufferedImage> backroundIMG = Optional.empty();
        try {
            backroundIMG = Optional.of(ImageIO.read(imgURL));
        } catch (IOException e) {
            e.printStackTrace();
        }
        return backroundIMG.get().getScaledInstance(backroundIMG.get().getWidth(), backroundIMG.get().getHeight(),
                Image.SCALE_DEFAULT);
    }

    /**
     * Sets the location of the window at the center of main monitor.
     * 
     * @param frameWidth width of frame
     * @param frameHeight height of frame
     */
    protected void setFrameInCenter(final int frameWidth, final int frameHeight) {
        this.setLocation(this.screenWidth - (int) (frameWidth / SCALE),
                this.screenHeight - (int) (frameHeight / SCALE));
    }
}
