package game.state;

import menu.windows.GameMenuGameOver;

/***
 * The game state that's run the end of the game.
 */
public class GameOverState implements GameState {

    private final GameMenuGameOver gameOver;

    /**
     * Creates a GameOverState.
     */
    public GameOverState() {
        this.gameOver = new GameMenuGameOver();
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
