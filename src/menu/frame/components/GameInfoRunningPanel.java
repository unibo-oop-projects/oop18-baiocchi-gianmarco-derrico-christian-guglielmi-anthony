package menu.frame.components;

import java.awt.Dimension;
import java.awt.GridLayout;

import javax.swing.JLabel;

import game.graphics.SpriteSheet;
import game.world.World;
import menu.frame.buttons.AbstractGameButton;

/**
 * This class models a {@link GamePanelImpl}.
 */
public class GameInfoRunningPanel extends GamePanelImpl {

    /**
     * Panel's height.
     */
    public static final int PANEL_HEIGHT = SpriteSheet.SPRITE_SIZE_IN_GAME; 
    /**
     * Panel's width.
     */
    public static final int PANEL_WIDTH = WorldCanvasImpl.CANVAS_SIZE;
    private static final long serialVersionUID = 1L;
    private final World world;
    private final JLabel timer;
    private final JLabel points;
    private final JLabel key;

    /**
     * Creates a {@code GameInfoRunningPanel}.
     * 
     * @param world link to {@link WorldImpl}
     */
    public GameInfoRunningPanel(final World world) {
        super(new GridLayout());
        this.world = world;
        this.timer = new GameLabelImpl();
        this.points = new GameLabelImpl();
        this.key = new GameLabelImpl();
        this.initializeLabels();
        this.disposeComponents();
    }

    /**
     * Sets the string of the timer.
     */
    public void render() {
        this.timer.setText(this.world.getGameTimer().toString());
        this.points.setText(this.world.getPlayerScore().getScore() + " points");
        if (!this.world.getKey().isPresent()) {
            this.key.setText("Key : true");
        }
    }

    private void initializeLabels() {
        this.timer.setText("00:00");
        this.timer.setFont(new GameFont().getDefaultGameFont());
        this.timer.setForeground(AbstractGameButton.TEXT_BUTTON_COLOR);
        this.points.setText("0 points");
        this.points.setFont(new GameFont().getDefaultGameFont());
        this.points.setForeground(AbstractGameButton.TEXT_BUTTON_COLOR);
        this.key.setText("Key : false");
        this.key.setFont(new GameFont().getDefaultGameFont());
        this.key.setForeground(AbstractGameButton.TEXT_BUTTON_COLOR);
    }

    private void disposeComponents() {
        this.add(this.timer);
        this.add(this.points);
        this.add(this.key);
        this.setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
    }
}
