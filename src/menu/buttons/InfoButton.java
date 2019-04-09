package menu.buttons;

import main.GameMain;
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
     */
    public InfoButton() {
        super(INFO);
        super.addActionListener(l -> {
            GameMain.GAME_STATE.getGameContext().getInfo();
        });
    }
}
