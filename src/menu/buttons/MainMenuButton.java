package menu.buttons;

import main.GameMain;
import menu.components.GameButtonImpl;

/**
 * This class extends {@link GameButtonImpl}. It allows easy management
 * of the commons behaviors and settings of the MainMenu button in case of one or
 * multiple uses within its own program. For further information see
 * {@link JButton} super class.
 */
public class MainMenuButton extends GameButtonImpl {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private static final String MAIN_MENU = "MAIN MENU";

    /**
     * Creates a "main menu" button.
     * 
     */
    public MainMenuButton() {
        super(MAIN_MENU);
        super.addActionListener(l -> {
            GameMain.GAME_STATE.getGameContext().getMainMenu();
        });
    }
}
