package game.state;

import menu.frame.GameMenuWinning;

/**
 * This class models the state of win in the game.
 * It models {@link GameState}.
 */
public class WinningState implements GameState {

    private final GameMenuWinning menuWinning;

    /**
     * Creates a {@code WinningState}.
     * 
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
