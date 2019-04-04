package menu.windows;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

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
     */
    public AbstractGameMenu(final ImageIcon backgroundImage) {
        super(new BorderLayout());
        this.southPanel = new GamePanelImpl(new GridBagLayout());
        this.northPanel = new GamePanelImpl(backgroundImage);

        southPanel.setBackground(Color.BLACK);
        northPanel.setBackground(Color.BLACK);
        drawButtonInPanel(southPanel);

        this.getContentPane().add(northPanel, BorderLayout.NORTH);
        this.getContentPane().add(new GamePanelImpl(), BorderLayout.CENTER);
        this.getContentPane().add(southPanel, BorderLayout.SOUTH);
        super.pack();
        super.setResizable(false);
        super.setFrameInCenter(this.getWidth(), this.getHeight());
        super.setVisible(true);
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

    private JFrame getFrame() {
        return this;
    }

    private void drawButtonInPanel(final JPanel panel) {
        final GridBagConstraints cnst = new GridBagConstraints();
        final JButton mainMenuButton = new MainMenuButton(getFrame());
        final JButton exitGameButton = new ExitButton();

        mainMenuButton.setBackground(Color.BLACK);
        exitGameButton.setBackground(Color.BLACK);

        cnst.insets = new Insets(DISTANCE_BUTTON, DISTANCE_BUTTON, DISTANCE_BUTTON, DISTANCE_BUTTON);
        cnst.gridx = 0;
        panel.add(mainMenuButton, cnst);
        cnst.gridx++;
        panel.add(exitGameButton, cnst);
    }
}
