package menu.windows;

import java.awt.BorderLayout;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;

import menu.buttons.ExitButton;
import menu.buttons.ResumeButton;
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
    private static final int HALF_SIZE = 2;
    private final Canvas canvas;
    private final JLabel timer;
    private final JDialog dialog;
    private final List<JButton> pickableObjects;

    /**
     * Constructor.
     * @param canvas : the canvas of the game
     * @param nPickableObjects : the number of possible pickable objects
     */
    public GameRunning(final Canvas canvas, final int nPickableObjects) {
        super();
        this.dialog = new GamePauseDialog(this);
        this.dialog.setLocationRelativeTo(this);
        this.dialog.setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        final JPanel northDialog = new GamePausePanel(new GridBagLayout());
        final JPanel centerDialog = new GamePausePanel(new GridBagLayout());
        final JButton resume = new ResumeButton(this.dialog);
        final JLabel pauseLabel = new PauseMenuLabel();
        final JButton exit = new ExitButton();
        exit.setForeground(Color.black);
        northDialog.add(pauseLabel);
        centerDialog.add(resume);
        centerDialog.add(exit);
        this.dialog.add(northDialog, BorderLayout.NORTH);
        this.dialog.add(centerDialog, BorderLayout.CENTER);
        this.dialog.setSize(new Dimension((int) (this.getSize().getHeight()),
                                          (int) (this.getSize().getWidth() / HALF_SIZE)));
        this.canvas = canvas;
        this.timer = new GameLabelImpl();
        this.initializeTimer();
        this.pickableObjects = new ArrayList<>(nPickableObjects);
        IntStream.range(0, nPickableObjects)
                 .mapToObj(n -> new GameButtonImpl())
                 .peek(b -> {
                     b.setText("PAUSA");
                     b.addActionListener(e -> {
                         this.dialog.setVisible(true);
                         this.dialog.setLocationRelativeTo(this);
                         this.dialog.requestFocus();
                     });
                 })
                 .forEach(b -> this.pickableObjects.add(b));
        final JPanel northPanel = new GamePanelImpl(new BorderLayout());
        this.drawComponentInPanel(northPanel);
        this.disposeComponent(northPanel);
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
        panel.add(timer, BorderLayout.WEST);
        this.pickableObjects.forEach(b -> panel.add(b, BorderLayout.CENTER));
        panel.setSize(super.getWidth(), PANEL_SIZE);
    }

    /**
     * Disposes the canvas and the panel in the JFrame.
     * @param panel : the panel to add in JFrame
     */
    private void disposeComponent(final JPanel panel) {
        super.setLayout(new BorderLayout());
        super.getContentPane().add(this.canvas, BorderLayout.CENTER);
        super.getContentPane().add(panel, BorderLayout.NORTH);
        super.setResizable(false);
        super.setVisible(true);
        super.pack();
        super.setFrameInCenter(this.getWidth(), this.getHeight());
        this.canvas.requestFocus();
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
