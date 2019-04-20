package menu.frame.components;

import java.awt.Color;

import javax.swing.JLabel;

/**
 * This models the label shown in the Game Pause menu.
 */
public class PauseMenuLabel extends GameLabelImpl {

    /**
     *
     */
    private static final long serialVersionUID = 1L;

    /**
     * Creates {@code PauseMenuLabel}.
     */
    public PauseMenuLabel() {
        super();
        super.setText("PAUSE");
        this.setForeground(Color.black);
        super.setHorizontalAlignment(JLabel.CENTER);
    }

}
