package menu.theme.buttons;

import menu.buttons.MainMenuButton;

/**
 * It represents a back button to return to the mainmenu from
 * theme menu.
 */
public class BackButtonImpl extends MainMenuButton {

    /**
     *
     */
    private static final long serialVersionUID = 5158587578483224358L;

    /**
     * Builds a button to back in the main menu window starting
     * from theme menu.
     */
    public BackButtonImpl() {
        super();
        this.setText("BACK");
    }
}
