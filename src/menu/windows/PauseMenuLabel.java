package menu.windows;

import java.awt.Color;

import javax.swing.JLabel;

import menu.components.GameFont;
import menu.components.GameLabelImpl;

/**
 * This models the label shown in the {@link GamePausePanel}.
 *
 */
public class PauseMenuLabel extends GameLabelImpl {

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
        this.setForeground(Color.black);
        super.setFont(font.getDefaultGameFont());
        super.setHorizontalAlignment(JLabel.CENTER);
    }

}
