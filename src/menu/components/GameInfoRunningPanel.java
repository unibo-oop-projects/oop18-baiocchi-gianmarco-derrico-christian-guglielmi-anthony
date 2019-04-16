package menu.components;

import java.awt.GridLayout;

import javax.swing.JLabel;

import graphics.SpriteSheet;
import graphics.WorldGraphicComponentImpl;

/**
 * This class models a {@link GamePanelImpl}.
 */
public class GameInfoRunningPanel extends GamePanelImpl {

    /**
     * Serial version.
     */
    private static final long serialVersionUID = 1L;
    private final JLabel timer;
    private final JLabel points;
    private final JLabel key;

    /**
     * Creates a new GameInfoRunningPanel.
     */
    public GameInfoRunningPanel() {
        super(new GridLayout());
        this.timer = new GameLabelImpl();
        this.points = new GameLabelImpl();
        this.key = new GameLabelImpl();
        this.initializeLabels();
        this.disposeComponents();
    }

    /**
     * Sets the string of the timer.
     * 
     * @param text the string to set
     */
    public void setTimerText(final String text) {
        this.timer.setText(text);
    }

    /**
     * Sets the number of the points.
     * 
     * @param points the number to show
     */
    public void setPoints(final int points) {
        this.points.setText(points + " points");
    }

    /**
     * Sets the key string to true.
     */
    public void setKeyTook() {
        this.key.setText("Key : true");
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
        this.setSize(WorldGraphicComponentImpl.CANVAS_SIZE, SpriteSheet.SPRITE_SIZE_IN_GAME / 2);
    }
}
