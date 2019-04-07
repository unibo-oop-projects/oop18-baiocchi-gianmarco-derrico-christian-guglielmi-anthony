package menu.buttons;

import javax.swing.JFrame;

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
     * @param frame : frame where button is set on.
     */
    public ResumeButton(final JFrame frame) {
        super("RESUME");
        this.addActionListener((a) -> {
            frame.setVisible(false);
        });
    }

}
