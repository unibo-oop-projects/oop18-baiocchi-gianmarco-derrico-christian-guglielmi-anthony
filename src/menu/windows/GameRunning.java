package menu.windows;

import java.awt.BorderLayout;
import java.awt.Canvas;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

import javax.swing.JButton;
import javax.swing.JPanel;

import menu.components.AbstractGameFrame;
import menu.components.GameButtonImpl;

/**
 * This class is the JFrame of running state.
 */
public class GameRunning extends AbstractGameFrame {

    /**
     *
     */
    private static final long serialVersionUID = 1L;
    private final Canvas canvas;
    private final JPanel panel;
    private final List<JButton> pickableObjects;

    /**
     * Constructor.
     * @param canvas : the canvas of the game
     * @param panel : the info panel
     * @param nPickableObjects : the number of possible pickable objects
     */
    public GameRunning(final Canvas canvas, final JPanel panel, final int nPickableObjects) {
        super();
        this.canvas = canvas;
        this.panel = panel;
        this.pickableObjects = new ArrayList<>(nPickableObjects);
        IntStream.range(0, nPickableObjects)
                 .mapToObj(n -> new GameButtonImpl())
                 .forEach(b -> this.pickableObjects.add(b));
        this.disposeComponent();
    }

    /**
     * Disposes the canvas and the panel in the JFrame.
     * @param panel : the panel to add in JFrame
     */
    private void disposeComponent() {
        super.setLayout(new BorderLayout());
        super.getContentPane().add(this.canvas, BorderLayout.CENTER);
        super.getContentPane().add(this.panel, BorderLayout.NORTH);
        super.setResizable(false);
        super.setVisible(true);
        super.pack();
        super.setLocationRelativeTo(null);
        this.canvas.requestFocus();
    }

}
