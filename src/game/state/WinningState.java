package game.state;

import menu.windows.GameMenuWinning;

/**
 * Winning state gets start winning GUI.
 */
public class WinningState implements GameState {

    private final GameMenuWinning menuWinning;

    /**
     * Creates a WinningState.
     * @param gameContext the game context handler. 
     */
    public WinningState(final GameContext gameContext) {
        this.menuWinning = new GameMenuWinning(gameContext);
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
