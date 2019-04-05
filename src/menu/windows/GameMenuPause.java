package menu.windows;

import java.awt.BorderLayout;
import java.awt.GridBagLayout;
import java.awt.LayoutManager;

import javax.swing.JPanel;

import menu.buttons.ExitButton;
import menu.buttons.ResumeButton;
import menu.components.AbstractGameFrame;
import menu.components.GameFrameImpl;

/**
 * This class implements the Game Pause Menu frame, as an extension of {@link AbstractGameFrame}.
 *
 */
public class GameMenuPause extends GameFrameImpl {

    /**
     *
     */
    private static final long serialVersionUID = 1L;
    private static final int DISTANCE_BUTTON = 10;

    /**
     * Builds the Pause frame.
     * @param lm : frame layout.
     */
    public GameMenuPause(final LayoutManager lm) {
        super(lm);
        final JPanel northPanel = new GamePausePanel(new GridBagLayout());
        final JPanel centerPanel = new GamePausePanel(new GridBagLayout());
        northPanel.add(new PauseMenuLabel());
        drawComponentInPanel(centerPanel, new ExitButton(), DISTANCE_BUTTON);
        drawComponentInPanel(centerPanel, new ResumeButton(), DISTANCE_BUTTON);
        this.add(northPanel, BorderLayout.NORTH);
        this.add(centerPanel, BorderLayout.CENTER);
        super.setVisible(true);
    }

}
