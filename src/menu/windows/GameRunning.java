package menu.windows;

import java.awt.BorderLayout;
import java.awt.Canvas;

import graphics.WorldCanvas;
import graphics.WorldCanvasImpl;
import menu.components.AbstractGameFrame;
import menu.components.GameInfoRunningPanel;
import model.World;

/**
 * This class is the JFrame of running state.
 */
public class GameRunning extends AbstractGameFrame {

    /**
     *
     */ 
    private static final long serialVersionUID = 1L;
    private final WorldCanvas canvas;
    private final GameInfoRunningPanel panel;

    /**
     * Creates the running frame.
     * 
     * @param world the link to {@link World}
     */
    public GameRunning(final World world) {
        super();
        this.canvas = new WorldCanvasImpl(world, world.getTheme());
        this.panel = new GameInfoRunningPanel(world);
        this.disposeComponent();
    }

    /**
     * Renders all the components.
     */
    public void render() {
        this.canvas.render();
        this.panel.render();
    }

    private void disposeComponent() {
        super.setLayout(new BorderLayout());
        if (this.canvas instanceof Canvas) {
        super.getContentPane().add((Canvas) this.canvas, BorderLayout.CENTER);
        } else {
            throw new ClassCastException();
        }
        super.getContentPane().add(this.panel, BorderLayout.NORTH);
        super.setResizable(false);
        super.setVisible(true);
        super.pack();
        super.setLocationRelativeTo(null);
        ((Canvas) this.canvas).requestFocus();
    }

}
