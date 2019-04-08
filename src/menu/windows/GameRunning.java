package menu.windows;

import java.awt.BorderLayout;
import java.awt.Canvas;
import java.awt.FlowLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import main.GameMain;
import menu.components.AbstractGameButton;
import menu.components.AbstractGameFrame;
import menu.components.GameButtonImpl;
import menu.components.GameFont;
import menu.components.GameLabelImpl;
import menu.components.GamePanelImpl;

/**
 * This class is the JFrame of running state.
 */
public class GameRunning extends AbstractGameFrame {

    /**
     *
     */
    private static final long serialVersionUID = 1L;
    private static final int PANEL_SIZE = 100;
    private final Canvas canvas;
    private final JLabel timer;
    private final List<JButton> pickableObjects;

    /**
     * Constructor.
     * @param canvas : the canvas of the game
     * @param nPickableObjects : the number of possible pickable objects
     */
    public GameRunning(final Canvas canvas, final int nPickableObjects) {
        super();
        this.canvas = canvas;
        this.timer = new GameLabelImpl();
        this.initializeTimer();
        this.pickableObjects = new ArrayList<>(nPickableObjects);
        IntStream.range(0, nPickableObjects)
                 .mapToObj(n -> new GameButtonImpl())
                 .peek(b -> {
                     b.setText("P");
                     b.addActionListener(e -> {
                         GameMain.GAME_STATE.getGameContext().getPause();
                         this.setEnabled(false);
                     });
                 })
                 .forEach(b -> this.pickableObjects.add(b));
        final JPanel northPanel = new GamePanelImpl(new FlowLayout());
        this.drawComponentInPanel(northPanel);
        this.disposeComponent(northPanel);
        this.pack();
    }

    /**
     * Sets the string of the timer.
     * @param text : the string to set
     */
    public void setTimerText(final String text) {
        this.timer.setText(text);
    }

    /**
     * This method draws the component on a JPanel.
     * @param panel : where to draw the components
     */
    private void drawComponentInPanel(final JPanel panel) {
        panel.add(timer);
        this.pickableObjects.forEach(b -> panel.add(b));
        panel.setSize(super.getWidth(), PANEL_SIZE);
    }

    /**
     * Disposes the canvas and the panel in the JFrame.
     * @param panel : the panel to add in JFrame
     */
    private void disposeComponent(final JPanel panel) {
        super.setLayout(new BorderLayout());
        super.getContentPane().add(panel, BorderLayout.NORTH);
        super.getContentPane().add(this.canvas, BorderLayout.CENTER);
        super.pack();
        super.setResizable(false);
        super.setFrameInCenter(this.getWidth(), this.getHeight());
        super.setVisible(true);
    }

    /**
     * Initialize timer label.
     */
    private void initializeTimer() {
        this.timer.setText("00:00");
        this.timer.setFont(new GameFont().getDefaultGameFont());
        this.timer.setForeground(AbstractGameButton.TEXT_BUTTON_COLOR);
    }
}
