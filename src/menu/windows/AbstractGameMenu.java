package menu.windows;

import java.awt.BorderLayout;
import java.awt.GridBagLayout;

import javax.swing.ImageIcon;
import javax.swing.JPanel;

import game.state.GameContext;
import menu.buttons.ExitButton;
import menu.buttons.MainMenuButton;
import menu.components.GameFrameImpl;
import menu.components.GamePanelImpl;

/**
 * This is the game menu where you can choose two different choices: main menu
 * or exits. This class is designed to automatically scale down based of the
 * main screen size. It implements specific game components that make standard
 * the overall design. For further information see {@link GameFrameImpl},
 * {@link GamePanelImpl}, {@link GameLabelImpl}, {@link MainMenuButton} and
 * {@link ExitButton} classes.
 */
public abstract class AbstractGameMenu extends GameFrameImpl {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private static final int DISTANCE_BUTTON = 20;

    private final JPanel southPanel;
    private final JPanel northPanel;

    /**
     * Creates a new GameMenuGameOver frame with default settings and specified background image.
     * 
     * @param backgroundImage the background image to be load.
     * @param gameContext the game context handler. 
     */
    public AbstractGameMenu(final GameContext gameContext, final ImageIcon backgroundImage) {
        super(new BorderLayout());
        final JPanel westInternalSouthPanel = new GamePanelImpl(new GridBagLayout());
        final JPanel eastInternalSouthPanel = new GamePanelImpl(new GridBagLayout());
        this.southPanel = new GamePanelImpl(new BorderLayout());
        this.northPanel = new GamePanelImpl(backgroundImage);
        drawComponentInPanel(westInternalSouthPanel, new MainMenuButton(gameContext), DISTANCE_BUTTON);
        drawComponentInPanel(eastInternalSouthPanel, new ExitButton(), DISTANCE_BUTTON);
        this.southPanel.add(westInternalSouthPanel, BorderLayout.WEST);
        this.southPanel.add(eastInternalSouthPanel, BorderLayout.EAST);
        this.getContentPane().add(northPanel, BorderLayout.NORTH);
        this.getContentPane().add(new GamePanelImpl(), BorderLayout.CENTER);
        this.getContentPane().add(southPanel, BorderLayout.SOUTH);
        super.pack();
        super.setResizable(false);
        super.setFrameInCenter(this.getWidth(), this.getHeight());
    }

    /**
     * Getter to northPanel frame.
     * @return the northPanel frame. 
     */
    protected JPanel getNorthPanel() {
        return this.northPanel; 
    }

    /**
     * Getter to southPanel frame.
     * @return the southPanel frame. 
     */
    protected JPanel getSoutPanelPanel() {
        return this.southPanel; 
    }
}
