package menu.windows;

import javax.swing.JLabel;

import menu.components.AbstractGameButton;
import menu.components.AbstractGameLabel;
import menu.components.GameFont;

/**
 * This models the label shown in the {@link GamePausePanel}.
 *
 */
public class PauseMenuLabel extends AbstractGameLabel {

    /**
     *
     */
    private static final long serialVersionUID = 1L;

    /**
     * To be modified.
     */
    public PauseMenuLabel() {
        super();
        final GameFont font = new GameFont();
        super.setText("PAUSE");
        super.setForeground(AbstractGameButton.TEXT_BUTTON_COLOR);
        super.setFont(font.getDefaultGameFont());
        super.setHorizontalAlignment(JLabel.CENTER);
    }

}
