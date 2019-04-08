package menu.buttons;

import java.awt.Color;

import javax.swing.JDialog;

import menu.components.AbstractGameButton;
import menu.windows.GamePauseDialog;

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
     * @param dialog : {@link GamePauseDialog} shown by {@code ResumeButton}.
     */
    public ResumeButton(final JDialog dialog) {
        super("RESUME ");
        this.setForeground(Color.black);
        this.addActionListener((a) -> {
            dialog.setVisible(false);
            dialog.transferFocus();
        });
    }

}
