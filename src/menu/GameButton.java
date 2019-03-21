package menu;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Toolkit;
import java.io.IOException;
import java.io.InputStream;

import javax.swing.Icon;
import javax.swing.JButton;

/**
 * This abstract class extends {@link JButton}, and must be implemented to
 * standardize the game design. This class allows easy management of the common
 * basic settings of the game button. For further information see {@link JButton} super class.
 */
public abstract class GameButton extends JButton {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private static final String URL_FONT = "/Videophreak.ttf";
    private static final Dimension SCREEN_SIZE = Toolkit.getDefaultToolkit().getScreenSize();
    private static final int FONT_SCALE = 27; 
    private static final int FONT_SIZE = (int) (SCREEN_SIZE.getHeight() / FONT_SCALE);
    private static final Color GREY = new Color(81, 81, 81);
    private static final Color MY_MAGENTA = new Color(241, 80, 158);

    private Font font;

    /**
     * Creates a button with no set text or icon.
     */
    public GameButton() {
        super();
        loadExternalFont(URL_FONT);
        this.setFont(font.deriveFont(Font.BOLD, FONT_SIZE));
        this.setForeground(MY_MAGENTA);
        this.setBackground(GREY);
        this.setBorder(null);
        this.setBorderPainted(false);
    }

    /**
     * Creates a button with initial text.
     * 
     * @param textButton button with text.
     */
    public GameButton(final String textButton) {
        this();
        this.setText(textButton);
    }

    /**
     * Creates a button with an icon.
     * 
     * @param icon the Icon image to display on the button.
     */
    public GameButton(final Icon icon) {
        this();
        this.setIcon(icon);
    }

    private void loadExternalFont(final String filePath) {
        final InputStream is = this.getClass().getResourceAsStream(filePath);
        try {
            this.font = Font.createFont(Font.TRUETYPE_FONT, is);
        } catch (FontFormatException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
