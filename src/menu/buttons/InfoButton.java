package menu.buttons;

import game.state.GameContext;
import menu.components.GameButtonImpl;

/**
 * This class extends {@link GameButtonImpl}. It allows easy management
 * of the commons behaviors and settings of the Info button in case of one or
 * multiple uses within its own program. For further information see
 * {@link JButton} super class.
 */
public class InfoButton extends GameButtonImpl {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private static final String INFO = "INFO";

    /**
     * Creates a "info" button.
     * 
     * @param gameContext the game context handler. 
     */
    public InfoButton(final GameContext gameContext) {
        super(INFO);
        super.addActionListener(l -> gameContext.requestInfoState());
    }
}
