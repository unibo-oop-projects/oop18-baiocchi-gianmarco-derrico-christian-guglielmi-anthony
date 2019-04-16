package menu.frame.components;

import javax.swing.JLabel;

import menu.frame.buttons.AbstractGameButton;

/**
 * This class is the sign in info menu.
 */
public class InfoLabel extends AbstractGameLabel {

    /**
     *
     */
    private static final long serialVersionUID = 1L;

    /**
     * Creates the info label for info window.
     */
    public InfoLabel() {
        super();
        final GameFont font = new GameFont();
        super.setText("INFO");
        super.setForeground(AbstractGameButton.TEXT_BUTTON_COLOR);
        super.setFont(font.getDefaultGameFont());
        super.setHorizontalAlignment(JLabel.CENTER);
    }

}
