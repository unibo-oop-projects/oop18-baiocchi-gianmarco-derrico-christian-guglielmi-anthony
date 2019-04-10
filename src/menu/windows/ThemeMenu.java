package menu.windows;

import java.awt.BorderLayout;
import java.awt.GridBagLayout;

import javax.swing.JPanel;

import game.state.GameContext;
import menu.buttons.ExitButton;
import menu.components.GameFrameImpl;
import menu.components.GamePanelImpl;
import menu.theme.buttons.BackButtonImpl;
import menu.theme.buttons.ChooseThemeLabelImpl;
import menu.theme.buttons.SaintSeiyaButtonImpl;
import menu.theme.buttons.SonicButtonImpl;
import menu.theme.buttons.SoraButtonImpl;
import menu.theme.buttons.ZeldaButtonImpl;

/**
 * Choosing menu theme class, that figures a menu to choose a theme
 * for the main game.
 */
public class ThemeMenu extends GameFrameImpl {

    /**
     *
     */
    private static final long serialVersionUID = 1L;
    private static final int DISTANCE_LABEL = 30;
    private static final int DISTANCE_BUTTON = 20;

    private JPanel northPanel = new GamePanelImpl(new GridBagLayout());
    private JPanel centerPanel = new GamePanelImpl(new BorderLayout());
    private final GameContext gameContext;

    /**
     * It initializes every button to choose the theme, adding them to the frame.
     * @param gameContext the game context handler.
     */
    public ThemeMenu(final GameContext gameContext) {
        super(new BorderLayout());
        this.gameContext = gameContext;
        this.drawFrame();
        super.getContentPane().add(northPanel, BorderLayout.NORTH);
        super.getContentPane().add(centerPanel, BorderLayout.CENTER);
        super.setSize(this.getWidth(), this.getWidth());
        super.pack();
        super.setResizable(false);
        super.setFrameInCenter(this.getWidth(), this.getHeight());
    }

    private void drawFrame() {
        this.northPanel = new GamePanelImpl(new GridBagLayout());
        this.centerPanel = new GamePanelImpl(new BorderLayout());

        final JPanel westCenterPanel = new GamePanelImpl(new BorderLayout());
        final JPanel eastCenterPanel = new GamePanelImpl(new BorderLayout());
        final JPanel westInternalSouthPanel = new GamePanelImpl(new GridBagLayout());
        final JPanel eastInternalSouthPanel = new GamePanelImpl(new GridBagLayout());

        drawComponentInPanel(northPanel, new ChooseThemeLabelImpl(), DISTANCE_LABEL);
        drawComponentInPanel(westInternalSouthPanel, new BackButtonImpl(this.gameContext), DISTANCE_BUTTON);
        drawComponentInPanel(eastInternalSouthPanel, new ExitButton(), DISTANCE_BUTTON);

        westCenterPanel.add(new SoraButtonImpl(this, this.gameContext), BorderLayout.NORTH);
        westCenterPanel.add(new ZeldaButtonImpl(this, this.gameContext), BorderLayout.CENTER);
        westCenterPanel.add(westInternalSouthPanel, BorderLayout.SOUTH);
        eastCenterPanel.add(new SaintSeiyaButtonImpl(this, this.gameContext), BorderLayout.NORTH);
        eastCenterPanel.add(new SonicButtonImpl(this, this.gameContext), BorderLayout.CENTER);
        eastCenterPanel.add(eastInternalSouthPanel, BorderLayout.SOUTH);

        centerPanel.add(westCenterPanel, BorderLayout.WEST);
        centerPanel.add(eastCenterPanel, BorderLayout.EAST);
    }
}
