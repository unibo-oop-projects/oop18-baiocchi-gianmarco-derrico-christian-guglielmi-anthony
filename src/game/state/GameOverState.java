package game.state;

import menu.windows.GameMenuGameOver;

/***
 * The game state that's run the end of the game.
 */
public class GameOverState implements GameState {

    private final GameMenuGameOver gameOver;

    /**
     * Creates a GameOverState.
     * @param gameContext the game context handler. 
     */
    public GameOverState(final GameContext gameContext) {
        this.gameOver = new GameMenuGameOver(gameContext);
    }
    /**
     * {@inheritDoc}
     */
    @Override
    public void runState() {
        this.gameOver.setVisible(true);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void closeFrameState() {
        this.gameOver.dispose();
    }
}
