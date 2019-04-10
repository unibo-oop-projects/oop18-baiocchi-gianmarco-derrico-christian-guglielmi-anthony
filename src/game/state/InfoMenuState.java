package game.state;

import menu.windows.InfoMenu;

/**
 * Info menu state that is opened from main menu.
 */
public class InfoMenuState implements GameState {

    private final InfoMenu info;

    /**
     * Creates the infoMenuState.
     * @param gameContext the game context handler. 
     */
    public InfoMenuState(final GameContext gameContext) {
        super();
        this.info = new InfoMenu(gameContext);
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
