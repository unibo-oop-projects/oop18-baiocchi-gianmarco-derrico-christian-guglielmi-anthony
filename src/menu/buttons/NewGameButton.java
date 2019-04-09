package menu.buttons;

import main.GameMain;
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
     */
    public NewGameButton() {
        super(START);
        super.addActionListener(l -> {
            GameMain.GAME_STATE.getGameContext().getChooseTheme();
        });
    }
}
