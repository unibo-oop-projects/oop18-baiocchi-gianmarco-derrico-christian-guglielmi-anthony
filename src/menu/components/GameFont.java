package menu.components;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.Toolkit;

import javax.swing.UIManager;

/**
 * This class generates an instance designed to create a new font. Use getter to get the font created.
 *
 */
public class GameFont {

    private static final Dimension SCREEN_SIZE = Toolkit.getDefaultToolkit().getScreenSize();
    private static final int FONT_SCALE = 27; 
    private static final long FONT_SIZE = Math.round((SCREEN_SIZE.getHeight() / FONT_SCALE));
//    private static final String URL_FONT = "/MenuComponents/FontButton/Videophreak.ttf";

    private final Font font;

    /**
     * Creates a new GameFont.
     */
    public GameFont() {
        this.font = UIManager.getDefaults().getFont("TabbedPane.font");
//        final InputStream is = this.getClass().getResourceAsStream(URL_FONT);
//        try {
//            this.font = Font.createFont(Font.TRUETYPE_FONT, is);
//        } catch (FontFormatException e) {
//            e.printStackTrace();
//        } catch (IOException e) {
//            e.printStackTrace();
//        }
    }

    /**
     * Getter a GameFont.
     * 
     * @return a font
     */
    public Font getFont() {
        return this.font;
    }

    /**
     * Getter a default GameFont with commons settings.
     * 
     * @return the font with default settings
     */
    public Font getDefaultGameFont() {
        return this.font.deriveFont(Font.BOLD, FONT_SIZE);
    }
}
