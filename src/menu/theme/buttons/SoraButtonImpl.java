package menu.theme.buttons;

import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JFrame;

import game.state.GameContext;

/**
 * It manages sora button in theme menu and extends AbstractThemeMenuButton.
 */
public class SoraButtonImpl extends AbstractThemeMenuButton {

    /**
     *
     */
    private static final long serialVersionUID = 1L;
    private static final int BUTTON_PROPORTION_SIZE = 3;
    private static final String FOLDER = "/ChooseThemeMenu";
    private static final String SORA_FOLDER_THEME = "/KingdomHeartsTheme";

    private final GameContext gameContext;

    /**
     * Constructor that load relative images into the button and
     * the mouseListener.
     * 
     * @param frame to close when button is pressed
     * @param gameContext the game context handler.
     */
    public SoraButtonImpl(final JFrame frame, final GameContext gameContext) {
        super();
        this.gameContext = gameContext;
        final int buttonSize = frame.getWidth() / BUTTON_PROPORTION_SIZE;
        final ImageIcon sora = new ImageIcon(new ImageIcon(
                               this.getClass().getResource(FOLDER + "/sora.png"))
                                              .getImage().getScaledInstance(buttonSize,
                                                                            buttonSize,
                                                                            Image.SCALE_SMOOTH));
        final ImageIcon kh = new ImageIcon(new ImageIcon(
                               this.getClass().getResource(FOLDER + "/kingdomHearts.png"))
                                              .getImage().getScaledInstance(buttonSize,
                                                                            buttonSize,
                                                                            Image.SCALE_SMOOTH));
        this.setIcon(sora);
        this.loadMouseListener(kh);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void chooseTheme() {
        this.gameContext.requestRunningState(SORA_FOLDER_THEME);
    }
}
