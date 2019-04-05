package game.state;

import java.awt.BorderLayout;

import menu.windows.GameMenuPause;

/**
 * This class models "Pause State".
 */
public class PauseState implements GameState {

    /**
     * {@inheritDoc}.
     */
    @Override
    public void runState() {
        new GameMenuPause(new BorderLayout());
    }

}
