package menu.windows;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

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

    /**
     * It initializes every button to choose the theme, adding them to the frame.
     */
    public ThemeMenu() {
        super(new BorderLayout());
        final JPanel northPanel = new GamePanelImpl(new FlowLayout());
        final JPanel southPanel = new GamePanelImpl(new FlowLayout());
        final JPanel centerPanel = new GamePanelImpl(new BorderLayout());
        final JPanel northCenterPanel = new GamePanelImpl(new FlowLayout());
        final JPanel southCenterPanel = new GamePanelImpl(new FlowLayout());
        northCenterPanel.add(new SoraButtonImpl(this));
        northCenterPanel.add(new SaintSeiyaButtonImpl(this));
        southCenterPanel.add(new ZeldaButtonImpl(this));
        southCenterPanel.add(new SonicButtonImpl(this));
        centerPanel.add(northCenterPanel, BorderLayout.NORTH);
        centerPanel.add(southCenterPanel, BorderLayout.SOUTH);
        northPanel.add(new ChooseThemeLabelImpl());
        southPanel.add(new BackButtonImpl(this));
        southPanel.add(new ExitButton());
        this.getContentPane().add(northPanel, BorderLayout.NORTH);
        this.getContentPane().add(southPanel, BorderLayout.SOUTH);
        this.getContentPane().add(centerPanel, BorderLayout.CENTER);
        this.setSize(this.getWidth(), this.getWidth());
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setFrameInCenter(this.getHeight(), this.getWidth());
        this.setResizable(false);
        this.setVisible(true);
    }
}
