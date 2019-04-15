package menu.buttons;

import game.state.GameContext;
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
     * @param gameContext the game context handler. 
     */
    public MainMenuButton(final GameContext gameContext) {
        super(MAIN_MENU);
        super.addActionListener(l -> gameContext.requestMainMenuState());
    }
}
