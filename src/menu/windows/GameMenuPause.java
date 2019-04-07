package menu.windows;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridBagLayout;

import javax.swing.JButton;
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
    private static final float OPACITY = 0.5f;

    /**
     * Builds the Pause frame.
     */
    public GameMenuPause() {
        super(new BorderLayout());
        final JPanel northPanel = new GamePausePanel(new GridBagLayout());
        final JPanel centerPanel = new GamePausePanel(new GridBagLayout());
        final JButton exit = new ExitButton();
        final JButton resume = new ResumeButton(this);
        exit.setForeground(Color.black);
        resume.setForeground(Color.black);
        northPanel.add(new PauseMenuLabel());
        northPanel.setBackground(Color.LIGHT_GRAY);
        northPanel.setOpaque(false);
        centerPanel.setOpaque(false);
        drawComponentInPanel(centerPanel, exit, DISTANCE_BUTTON);
        drawComponentInPanel(centerPanel, resume, DISTANCE_BUTTON);
        this.add(northPanel, BorderLayout.NORTH);
        this.add(centerPanel, BorderLayout.CENTER);
        this.setFrameInCenter(this.getWidth(), this.getHeight());
        this.setUndecorated(true);
        this.setOpacity(OPACITY);
    }

}
