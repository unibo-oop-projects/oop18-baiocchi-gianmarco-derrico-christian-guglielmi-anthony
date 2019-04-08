package menu.windows;

import java.awt.BorderLayout;

import javax.swing.JDialog;
import javax.swing.JFrame;

import game.engine.GameEngine;

/**
 * This class models a {@link JDialog} shown when {@link GameEngine} is paused.
 */
public class GamePauseDialog extends JDialog {

    /**
     *
     */
    private static final long serialVersionUID = 1L;
    private static final float OPACITY = 0.7f;

    /**
     * Builds the {@code GamePauseDialog}.
     * @param frame : frame that contains {@code GamePauseDialog}.
     */
    public GamePauseDialog(final JFrame frame) {
        super(frame);
        this.setLayout(new BorderLayout());
        this.setUndecorated(true);
        this.setOpacity(OPACITY);
    }

}
