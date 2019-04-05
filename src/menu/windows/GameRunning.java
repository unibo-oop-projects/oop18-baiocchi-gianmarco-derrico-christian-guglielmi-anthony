package menu.windows;

import java.awt.BorderLayout;
import java.awt.Canvas;
import java.awt.Color;
import java.awt.FlowLayout;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

import javax.swing.JButton;
import javax.swing.JPanel;

import menu.components.AbstractGameFrame;
import menu.components.GameButtonImpl;
import menu.components.GamePanelImpl;

/**
 * 
 */
public class GameRunning extends AbstractGameFrame {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private static final int PANEL_SIZE = 100;
    private final Canvas canvas;
    private final JButton timer;
    private final List<JButton> pickableObjects;

    /**
     * Constructor.
     * @param canvas : the canvas of the game
     * @param nPickableObjects : the number of possible pickable objects
     */
    public GameRunning(final Canvas canvas, final int nPickableObjects) {
        super();
        this.canvas = canvas;
        this.timer = new GameButtonImpl("00:00");
        this.pickableObjects = new ArrayList<>(nPickableObjects);
        IntStream.range(0, nPickableObjects).mapToObj(n -> new GameButtonImpl())
                                      .peek(b -> {
                                                     b.setBackground(Color.GRAY);
                                                 })
                                      .forEach(b -> this.pickableObjects.add(b));
        System.out.println(this.pickableObjects.size() + " " + nPickableObjects);
        final JPanel northPanel = new GamePanelImpl(new FlowLayout());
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

    private void drawComponentInPanel(final JPanel panel) {
        panel.add(timer);
        this.pickableObjects.forEach(b -> {
                                            panel.add(b);
                                        });
        panel.setSize(super.getWidth(), PANEL_SIZE);
    }

    private void disposeComponent(final JPanel panel) {
        super.setLayout(new BorderLayout());
        super.add(panel, BorderLayout.NORTH);
        super.add(this.canvas, BorderLayout.CENTER);
        super.pack();
        super.setResizable(false);
        super.setFrameInCenter(this.getWidth(), this.getHeight());
        super.setVisible(true);
    }
}
