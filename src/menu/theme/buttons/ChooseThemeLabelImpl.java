package menu.theme.buttons;

import javax.swing.JLabel;

import menu.components.AbstractGameButton;
import menu.components.GameFont;
import menu.components.GameLabelImpl;

/**
 * This class extends from GameLabelImpl and it represents the sign
 * in theme menu.
 */
public class ChooseThemeLabelImpl extends GameLabelImpl {

    /**
     *
     */
    private static final long serialVersionUID = 1L;

    /**
     * Sets the string to show, color, and horizontal alignment
     * of the label.
     */
    public ChooseThemeLabelImpl() {
       super();
       final GameFont font = new GameFont();
       super.setText("CHOOSE YOUR GAME THEME");
       super.setForeground(AbstractGameButton.TEXT_BUTTON_COLOR);
       super.setFont(font.getDefaultGameFont());
       super.setHorizontalAlignment(JLabel.CENTER);
    }
}
