package game.state;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridBagLayout;

import javax.swing.JButton;
import javax.swing.JPanel;

import menu.buttons.ExitButton;
import menu.buttons.ResumeButton;
import menu.components.GameFrameImpl;
import menu.windows.GamePausePanel;
import menu.windows.PauseMenuLabel;

/**
 * This class models the Pause State of the game.
 */
public class PauseState implements GameState {

    private final GameFrameImpl pauseFrame;
    private final GameState running;
    private static final float OPACITY = 0.7f;

    /**
     * Builds PauseState.
     * @param running previous running state.
     */
    public PauseState(final GameState running) {
        this.running = running;
        this.pauseFrame = new GameFrameImpl(new BorderLayout());
        this.pauseFrame.setVisible(false);
        this.pauseFrame.setUndecorated(true);
        this.pauseFrame.setOpacity(OPACITY);
        final JPanel centerPanel = new GamePausePanel(new GridBagLayout());
        final JPanel northPanel = new GamePausePanel(new GridBagLayout());
        northPanel.add(new PauseMenuLabel());
        final JButton exit = new ExitButton();
        exit.setForeground(Color.black);
        final JButton resume = new ResumeButton(this);
        centerPanel.add(resume);
        centerPanel.add(exit);
        this.pauseFrame.add(northPanel, BorderLayout.NORTH);
        this.pauseFrame.add(centerPanel, BorderLayout.CENTER);
        this.pauseFrame.setLocationRelativeTo(null);
    }

    /**
     * {@inheritDoc}.
     */
    @Override
    public void runState() {
        this.pauseFrame.setVisible(true);
        this.running.closeFrameState();
    }

    /**
     * {@inheritDoc}.
     */
    @Override
    public void closeFrameState() {
        this.running.runState();
        this.pauseFrame.dispose();
    }

}
