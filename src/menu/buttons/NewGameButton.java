package menu.buttons;

import game.state.GameContext;
import menu.components.GameButtonImpl;

/**
 * This class extends {@link GameButtonImpl}. It allows easy management of the
 * commons behaviors and settings of the NewGame button in case of one or
 * multiple uses within its own program. For further information see
 * {@link JButton} super class.
 */
public class NewGameButton extends GameButtonImpl {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;

    private static final String START = "NEW GAME";

    /**
     * Creates a "new game" button.
     * 
     * @param gameContext the game context handler. 
     */
    public NewGameButton(final GameContext gameContext) {
        super(START);
        super.addActionListener(l -> gameContext.requestChooseThemeState());
    }
}
