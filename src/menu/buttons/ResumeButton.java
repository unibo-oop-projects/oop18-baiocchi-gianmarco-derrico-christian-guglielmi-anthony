package menu.buttons;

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
     */
    public ResumeButton() {
        super("RESUME");
        this.addActionListener((a) -> {
            System.out.println("Resume");
            System.exit(0);
        });
    }

}
