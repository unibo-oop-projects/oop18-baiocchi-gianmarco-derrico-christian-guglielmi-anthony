package game.state;

import menu.windows.GameMenuPause;

/**
 * This class models "Pause State".
 */
public class PauseState implements GameState {

    private final GameMenuPause menuPause;

    /**
     * Creates a PauseState.
     */
    public PauseState() {
        this.menuPause = new GameMenuPause();
    }

    /**
     * {@inheritDoc}.
     */
    @Override
    public void runState() {
        this.menuPause.setVisible(true);
    }

}
