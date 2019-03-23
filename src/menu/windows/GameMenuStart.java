package menu.windows;

import java.awt.BorderLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.net.URL;

import javax.swing.JPanel;

import menu.components.AbstractGameButton;
import menu.components.GameButtonImpl;
import menu.components.GameFrameImpl;
import menu.components.GameLabelImpl;
import menu.components.GamePanelImpl;

/**
 * This is the initial game menu where you can choose different choices
 * including new game, options and exits. This class is designed to
 * automatically scale down based of the main screen size. It implements
 * specific game components that make standard the overall design. For further
 * information see {@link GameFrameImpl}, {@link GamePanelImpl}, {@link GameLabelImpl} and
 * {@link GameButtonImpl} classes.
 *
 */
public class GameMenuStart extends GameFrameImpl {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private static final int DISTANCE_BUTTON = 20;
    private static final String START = "NEW GAME";
    private static final String OPTIONS = "OPTIONS";
    private static final String EXIT = "EXIT";
    private static final URL IMG_URL_WEST = ClassLoader.getSystemResource("Bomberman_Background_West.png");
    private static final URL IMG_URL_EAST = ClassLoader.getSystemResource("Bomberman_Background_East.png");

    /**
     * Constructs a new GameMenuStart frame with default settings.
     */
    public GameMenuStart() {
        super();
        final JPanel eastPanel = new GamePanelImpl(new BorderLayout());
        final JPanel westPanel = new GamePanelImpl(IMG_URL_WEST);
        final JPanel internalJpanel = new GamePanelImpl(new GridBagLayout());

        drawButtonInPanel(internalJpanel);
        eastPanel.add(new GameLabelImpl(IMG_URL_EAST), BorderLayout.NORTH);
        eastPanel.add(internalJpanel, BorderLayout.CENTER);

        this.setLayout(new BorderLayout());
        this.add(westPanel, BorderLayout.WEST);
        this.add(eastPanel, BorderLayout.EAST);
        this.pack();
        this.setFrameInCenter(this.getWidth(), this.getHeight());
        this.setVisible(true);
    }

    private void drawButtonInPanel(final JPanel internalJpanel) {
        final GridBagConstraints cnst = new GridBagConstraints();
        final AbstractGameButton startGame = new GameButtonImpl(START);
        final AbstractGameButton optionGame = new GameButtonImpl(OPTIONS);
        final AbstractGameButton exitGame = new GameButtonImpl(EXIT);

        exitGame.addActionListener(l -> System.exit(0));
//        AGGIUNGERE ACTIONLISTENER A OPTIONGAME
//        startGame.addActionListener(l -> );
//        optionGame.addActionListener(l -> );

        cnst.insets = new Insets(DISTANCE_BUTTON, DISTANCE_BUTTON, DISTANCE_BUTTON, DISTANCE_BUTTON);
        cnst.gridy = 0;
        internalJpanel.add(startGame, cnst);
        cnst.gridy++;
        internalJpanel.add(optionGame, cnst);
        cnst.gridy++;
        internalJpanel.add(exitGame, cnst);
    }
}
