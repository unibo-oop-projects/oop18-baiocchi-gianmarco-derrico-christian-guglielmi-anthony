package game.state;

import menu.windows.GameMenuWinning;

/**
 * Winning state gets start winning GUI.
 */
public class WinningState implements GameState {

    /**
     * {@inheritDoc}
     */
    @Override
    public void runState() {
        new GameMenuWinning();
    }

}
