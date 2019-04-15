package menu.theme.buttons;

import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JFrame;

import game.state.GameContext;

/**
 * It manages saint seiya button in theme menu and extends AbstractThemeMenuButton.
 */
public class SaintSeiyaButtonImpl extends AbstractThemeMenuButton {

    /**
     *
     */
    private static final long serialVersionUID = 1L;
    private static final int BUTTON_PROPORTION_SIZE = 3;
    private static final String FOLDER = "/ChooseThemeMenu";
    private static final String SEIYA_FOLDER_THEME = "/SaintSeiyaTheme";

    private final GameContext gameContext;

    /**
     * Constructor that load relative images into the button and
     * the mouseListener.
     * 
     * @param frame to close when button is pressed
     * @param gameContext the game context handler.
     */
    public SaintSeiyaButtonImpl(final JFrame frame, final GameContext gameContext) {
        super();
        this.gameContext = gameContext;
        final int buttonSize = frame.getWidth() / BUTTON_PROPORTION_SIZE;
        final ImageIcon saintSeiya = new ImageIcon(new ImageIcon(
                                 this.getClass().getResource(FOLDER + "/saintSeiya.png"))
                                                .getImage().getScaledInstance(buttonSize,
                                                                              buttonSize,
                                                                              Image.SCALE_SMOOTH));
        final ImageIcon saintSeiyaLogo = new ImageIcon(new ImageIcon(
                             this.getClass().getResource(FOLDER + "/saintSeiyaLogo.png"))
                                            .getImage().getScaledInstance(buttonSize,
                                                                          buttonSize,
                                                                          Image.SCALE_SMOOTH));
        this.setIcon(saintSeiya);
        this.loadMouseListener(saintSeiyaLogo);
    }


    /**
     * {@inheritDoc}
     */
    @Override
    public void chooseTheme() {
        this.gameContext.requestRunningState(SEIYA_FOLDER_THEME);
    }
}
