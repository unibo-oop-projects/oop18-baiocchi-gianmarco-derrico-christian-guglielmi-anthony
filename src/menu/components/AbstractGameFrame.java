/**
 * 
 */
package menu.components;

import java.awt.Dimension;
import java.awt.LayoutManager;
import java.awt.Toolkit;
import java.net.URL;

import javax.swing.ImageIcon;
import javax.swing.JFrame;

/**
 * This abstract class extends {@link JFrame}, and must be implemented to
 * standardize the game design. This class allows easy management of the common
 * basic settings of the game frame. For further information see {@link JFrame} super class.
 */
public abstract class AbstractGameFrame extends JFrame {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private static final String TITLE = "Bomberman";
    private static final URL IMG_URL_ICON = ClassLoader.getSystemResource("MenuComponents/Images/Icon.png");
    private static final Dimension SCREEN_SIZE = Toolkit.getDefaultToolkit().getScreenSize();
    private static final double SCALE = 2;

    /**
     * Creates a new game frame with default settings.
     */
    public AbstractGameFrame() {
        super();
        final int screenWidth;
        final int screenHeight;
        screenWidth = (int) (SCREEN_SIZE.getWidth() / SCALE);
        screenHeight = (int) (SCREEN_SIZE.getHeight() / SCALE);
        super.setTitle(TITLE);
        super.setIconImage(new ImageIcon(IMG_URL_ICON).getImage());
        super.setSize(screenWidth, screenHeight);
        super.setDefaultCloseOperation(EXIT_ON_CLOSE);
        super.setLocationByPlatform(true);
    }

    /**
     * Creates a new game frame with default settings and layout manager.
     * 
     * @param manager the LayoutManager
     */
    public AbstractGameFrame(final LayoutManager manager) {
        this();
        super.setLayout(manager);
    }

}
