package menu.theme.buttons;

import javax.swing.JLabel;

import menu.components.AbstractGameButton;
import menu.components.GameFont;
import menu.components.GameLabelImpl;

/**
 * This class extends from {@link GameLabelImpl} and it represents the relative sign
 * in theme menu.
 */
public class ChooseThemeLabelImpl extends GameLabelImpl {

    /**
     *
     */
    private static final long serialVersionUID = 1L;

    /**
     * Create {@code ChooseThemeLabelImpl} and sets the string to show, its font, and horizontal alignment.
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
