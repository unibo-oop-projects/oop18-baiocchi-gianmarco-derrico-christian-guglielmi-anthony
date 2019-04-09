package game.state;

import menu.windows.InfoMenu;

/**
 * Info menu state that is opened from main menu.
 */
public class InfoMenuState implements GameState {

    private final InfoMenu info;

    /**
     * Creates the infoMenuState.
     */
    public InfoMenuState() {
        super();
        this.info = new InfoMenu();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void runState() {
        this.info.setVisible(true);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void closeFrameState() {
        this.info.dispose();
    }
}
