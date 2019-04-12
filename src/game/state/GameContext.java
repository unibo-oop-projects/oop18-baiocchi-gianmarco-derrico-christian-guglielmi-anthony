package game.state;

import java.util.Optional;

/**
 * This is a game context, it's going to delegate the behavior to the state
 * implementation. In other words, all incoming requests will be handled by the
 * concrete implementation of the state. Moreover its task is to check that the
 * new state to be implemented is not the same as the one in progress.
 *
 */
public class GameContext {

    private Optional<GameState> currentState;
    private final MainMenuState mainMenu;
    private final ChooseThemeState chooseTheme;
    private final GameOverState gameOver;
    private final WinningState winner;
    private final InfoMenuState info;
    private Optional<PauseState> pause;
    private Optional<RunningState> runningState;
    /**
     *
     */
    public GameContext() {
        this.currentState = Optional.empty();
        this.mainMenu = new MainMenuState(this);
        this.chooseTheme = new ChooseThemeState(this);
        this.gameOver = new GameOverState(this);
        this.winner = new WinningState(this);
        this.info = new InfoMenuState(this);
        this.pause = Optional.empty();
        this.runningState = Optional.empty();
    }

    /**
     * A getter to get the current game state.
     *
     * @return the current game state
     */
    public GameState getCurrentState() {
        return currentState.get();
    }

    /**
     * A setter to set the new game state.
     *
     * @param newState the new game state to set
     */
    public void setNewState(final GameState newState) {
        final String currentStateName = this.currentState.getClass().getSimpleName();
        final String newStateName = newState.getClass().getSimpleName();
        if (!currentStateName.equals(newStateName)) {
            changeState(newState);
            newState.runState();
        }
    }

    /**
     * @return the mainMenu
     */
    public MainMenuState getMainMenu() {
        setNewState(mainMenu);
        return mainMenu;
    }

    /**
     * @return the chooseTheme
     */
    public ChooseThemeState getChooseTheme() {
        setNewState(chooseTheme);
        return chooseTheme;
    }

    /**
     * @return the gameOver
     */
    public GameOverState getGameOver() {
        setNewState(gameOver);
        return gameOver;
    }

    /**
     * @return the winner
     */
    public WinningState getWinner() {
        setNewState(winner);
        return winner;
    }

    /**
     * @return the info
     */
    public InfoMenuState getInfo() {
        setNewState(info);
        return info;
    }

    /**
     *
     * @param folder the theme folder.
     * @return the running state.
     */
    public RunningState getRunning(final String folder) {
        runningState = Optional.of(new RunningState(this, folder));
        setNewState(runningState.get());
        return runningState.get();
    }

    /**
    * @return the running state.
    */
    public PauseState getPause() {
        pause = Optional.of(new PauseState(this.runningState.get()));
        setNewState(pause.get());
        return pause.get();
    }

    private void changeState(final GameState newState) {
        if (this.currentState.isPresent()) {
            this.currentState.get().closeFrameState();
        }
        this.currentState = Optional.of(newState);
        newState.runState();
        if (newState.equals(gameOver)) {
            this.runningState.get().disposeFrame();
            this.runningState.get().stopLoop();
        }
    }
}
