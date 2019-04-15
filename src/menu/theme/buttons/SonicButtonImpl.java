package menu.theme.buttons;

import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JFrame;

import game.state.GameContext;

/**
 * It manages sonic button in theme menu and extends AbstractThemeMenuButton.
 */
public class SonicButtonImpl extends AbstractThemeMenuButton {

    /**
     *
     */
    private static final long serialVersionUID = 1L;
    private static final int BUTTON_PROPORTION_SIZE = 3;
    private static final String FOLDER = "/ChooseThemeMenu";
    private static final String SONIC_FOLDER_THEME = "/SonicTheme";

    private final GameContext gameContext;

    /**
     * Constructor that load relative images into the button and
     * the mouseListener.
     * 
     * @param frame to close when button is pressed
     * @param gameContext the game context handler.
     */
    public SonicButtonImpl(final JFrame frame, final GameContext gameContext) {
        super();
        this.gameContext = gameContext;
        final int buttonSize = frame.getWidth() / BUTTON_PROPORTION_SIZE;
        final ImageIcon sonic = new ImageIcon(new ImageIcon(
                                this.getClass().getResource(FOLDER + "/sonic.png"))
                                               .getImage().getScaledInstance(buttonSize,
                                                                             buttonSize,
                                                                             Image.SCALE_SMOOTH));
        final ImageIcon sonicLogo = new ImageIcon(new ImageIcon(
                                    this.getClass().getResource(FOLDER + "/sonicLogo.png"))
                                                   .getImage().getScaledInstance(buttonSize,
                                                                                 buttonSize,
                                                                                 Image.SCALE_SMOOTH));
        this.setIcon(sonic);
        this.loadMouseListener(sonicLogo);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void chooseTheme() {
        this.gameContext.requestRunningState(SONIC_FOLDER_THEME);
    }
}
