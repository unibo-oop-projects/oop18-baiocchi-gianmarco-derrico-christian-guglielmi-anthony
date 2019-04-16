/**
 *
 */
package menu.frame;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagLayout;

import javax.swing.JButton;
import javax.swing.JPanel;

import game.state.GameState;
import menu.frame.buttons.ExitButton;
import menu.frame.buttons.ResumeButton;
import menu.frame.components.GamePausePanel;
import menu.frame.components.PauseMenuLabel;

/**
 * This class models the Game Menu Pause.
 */
public class GameMenuPause extends GameFrameImpl {

    /**
     *
     */
    private static final long serialVersionUID = 1L;
    private static final int DISTANCE_BUTTON = 40;
    private static final float OPACITY = 0.7f;

     /**
     * Creates {@code GameMenuPause}.
     *
     *  @param pause {@link GameState}
     *  @param gameRunningSize dimension of Game Running frame
     */
    public GameMenuPause(final GameState pause, final Dimension gameRunningSize) {
        super(new BorderLayout());
        this.setVisible(false);
        this.setUndecorated(true);
        this.setOpacity(OPACITY);
        final JPanel centerPanel = new GamePausePanel(new BorderLayout());
        final JPanel westInternalCenterPanel = new GamePausePanel(new GridBagLayout());
        final JPanel eastInternalcenterPanel = new GamePausePanel(new GridBagLayout());
        final JPanel northPanel = new GamePausePanel(new GridBagLayout());
        northPanel.add(new PauseMenuLabel());
        final JButton exit = new ExitButton();
        exit.setForeground(Color.black);
        final JButton resume = new ResumeButton(pause);
        centerPanel.add(resume, BorderLayout.EAST);
        centerPanel.add(exit, BorderLayout.WEST);
        drawComponentInPanel(westInternalCenterPanel, resume, DISTANCE_BUTTON);
        drawComponentInPanel(eastInternalcenterPanel, exit, DISTANCE_BUTTON);
        centerPanel.add(westInternalCenterPanel, BorderLayout.WEST);
        centerPanel.add(eastInternalcenterPanel, BorderLayout.EAST);
        this.add(northPanel, BorderLayout.CENTER);
        this.add(centerPanel, BorderLayout.SOUTH);
        this.setSize(gameRunningSize);
        this.setLocationRelativeTo(null);
    }

}
