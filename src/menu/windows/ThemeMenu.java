package menu.windows;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.JFrame;
import javax.swing.JPanel;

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

    /**
     * It initializes every button to choose the theme, adding them to the frame.
     */
    public ThemeMenu() {
        super(new BorderLayout());
        final JPanel northPanel = new GamePanelImpl(new GridBagLayout());
        final JPanel centerPanel = new GamePanelImpl(new BorderLayout());
        final JPanel westCenterPanel = new GamePanelImpl(new BorderLayout());
        final JPanel centerCenterPanel = new GamePanelImpl();
        final JPanel eastCenterPanel = new GamePanelImpl(new BorderLayout());
        final JPanel westInternalSouthPanel = new GamePanelImpl(new GridBagLayout());
        final JPanel eastInternalSouthPanel = new GamePanelImpl(new GridBagLayout());
        drawComponentInPanel(northPanel, new ChooseThemeLabelImpl(), DISTANCE_LABEL);
        drawComponentInPanel(westInternalSouthPanel, new BackButtonImpl(this), DISTANCE_BUTTON);
        drawComponentInPanel(eastInternalSouthPanel, new ExitButton(), DISTANCE_BUTTON);
        westCenterPanel.add(new SoraButtonImpl(this), BorderLayout.NORTH);
        westCenterPanel.add(new ZeldaButtonImpl(this), BorderLayout.CENTER);
        westCenterPanel.add(westInternalSouthPanel, BorderLayout.SOUTH);
        eastCenterPanel.add(new SaintSeiyaButtonImpl(this), BorderLayout.NORTH);
        eastCenterPanel.add(new SonicButtonImpl(this), BorderLayout.CENTER);
        eastCenterPanel.add(eastInternalSouthPanel, BorderLayout.SOUTH);
        centerPanel.add(westCenterPanel, BorderLayout.WEST);
        centerPanel.add(centerCenterPanel, BorderLayout.CENTER);
        centerPanel.add(eastCenterPanel, BorderLayout.EAST);
        super.getContentPane().add(northPanel, BorderLayout.NORTH);
        super.getContentPane().add(centerPanel, BorderLayout.CENTER);
        super.setSize(this.getWidth(), this.getWidth());
        super.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        super.pack();
        super.setResizable(false);
        super.setFrameInCenter(this.getWidth(), this.getHeight());
        super.setVisible(true);
    }

    private void drawComponentInPanel(final JPanel panel, final Component component, final int distance) {
        final GridBagConstraints cnst = new GridBagConstraints();
        cnst.insets = new Insets(distance, distance, distance, distance);
        panel.add(component, cnst);
    }
}
