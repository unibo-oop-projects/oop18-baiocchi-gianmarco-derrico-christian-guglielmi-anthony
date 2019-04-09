package menu.theme.buttons;

import java.io.IOException;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.ImageIcon;

import menu.components.AbstractGameButton;
import menu.mouselisteners.ThemeMouseListener;
import sounds.SoundImpl;

/**
 * Abstract class that sets all parameters for the theme menu button.
 */
public abstract class AbstractThemeMenuButton extends AbstractGameButton {

    /**
     *
     */
    private static final long serialVersionUID = 1L;
    private static final String FOLDER = "/ChooseThemeMenu";

    /**
     * Constructor that sets the theme menu button with the image, size, mouselistener and
     * actionlistener.
     */
    public AbstractThemeMenuButton() {
        super();
        this.setBorderPainted(false);
        this.addActionListener(a -> this.chooseTheme());
    }

    /**
     * It adds a new mouseListener to the button.
     * @param select image is shown when mouse is over the button
     */
    public void loadMouseListener(final ImageIcon select) {
        try {
            this.addMouseListener(new ThemeMouseListener(new SoundImpl(FOLDER + "/select.wav"), this, select));
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }

    /**
     * Method that selects the theme to load in a new game.
     */
    public abstract void chooseTheme();
}
