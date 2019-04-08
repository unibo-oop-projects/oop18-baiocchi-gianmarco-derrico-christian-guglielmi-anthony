package menu.windows;

import java.awt.LayoutManager;

import menu.components.AbstractGamePanel;

/**
 * This class models the Panel shown in {@link GameMenuPause}.
 *
 */
public class GamePausePanel extends AbstractGamePanel {

    /**
     *
     */
    private static final long serialVersionUID = 1L;

    /**
     * Builds GamePausePanel.
     * @param lm : the current font.
     */
    public GamePausePanel(final LayoutManager lm) {
        super(lm);
        this.setOpaque(false);
    }

}
