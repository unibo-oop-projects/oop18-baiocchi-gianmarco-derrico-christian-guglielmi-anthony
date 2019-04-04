package menu.theme.buttons;

import javax.swing.JFrame;

import game.state.MainMenuState;
import game.state.StateController;
import menu.components.AbstractGameButton;

/**
 * It represents a back button to return to the mainmenu from
 * theme menu.
 */
public class BackButtonImpl extends AbstractGameButton {

    /**
     *
     */
    private static final long serialVersionUID = 5158587578483224358L;

    /**
     * Builds a button to back in the main menu window starting
     * from theme menu.
     * @param frame to close when the button is pressed
     */
    public BackButtonImpl(final JFrame frame) {
        super("BACK");
        this.addActionListener(a -> {
            StateController.getGameContext().setNewState(new MainMenuState());
            frame.dispose();
        });
    }
}
