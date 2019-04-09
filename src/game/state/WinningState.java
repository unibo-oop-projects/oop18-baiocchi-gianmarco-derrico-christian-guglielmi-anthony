package game.state;

import menu.windows.GameMenuWinning;

/**
 * Winning state gets start winning GUI.
 */
public class WinningState implements GameState {

    private final GameMenuWinning menuWinning;

    /**
     * Creates a WinningState.
     */
    public WinningState() {
        this.menuWinning = new GameMenuWinning();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void runState() {
        this.menuWinning.validate();
        this.menuWinning.setVisible(true);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void closeFrameState() {
        this.menuWinning.dispose();
    }

}
