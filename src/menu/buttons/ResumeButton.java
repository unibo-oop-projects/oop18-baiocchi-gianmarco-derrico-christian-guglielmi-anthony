package menu.buttons;

import java.awt.Color;

import game.state.GameState;
import menu.components.AbstractGameButton;

/**
 * This class models the Resume Button.
 */
public class ResumeButton extends AbstractGameButton {

    /**
     *
     */
    private static final long serialVersionUID = 1L;

    /**
     * Builds Resume button.
     * @param pause : State Pause that has to be killed.
     */
    public ResumeButton(final GameState pause) {
        super("RESUME ");
        this.setForeground(Color.black);
        this.addActionListener((a) -> {
            pause.closeFrameState();
        });
    }

}
