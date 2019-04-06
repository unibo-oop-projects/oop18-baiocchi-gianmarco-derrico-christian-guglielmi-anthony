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
    private final InfoState info;
    private final PauseState pause;

    /**
     * 
     */
    public GameContext() {
        this.currentState = Optional.empty();
        this.mainMenu = new MainMenuState();
        this.chooseTheme = new ChooseThemeState();
        this.gameOver = new GameOverState();
        this.winner = new WinningState();
        this.info = new InfoState();
        this.pause = new PauseState();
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
    public InfoState getInfo() {
        setNewState(info);
        return info;
    }

    /**
     * @return the pause
     */
    public PauseState getPause() {
        setNewState(pause);
        return pause;
    }

    /**
     * 
     * @param folder the theme folder.
     * @return the running state.
     */
    public RunningState getRunning(final String folder) {
        final RunningState running = new RunningState(folder);
        setNewState(running);
        return running;
    }

//    /**
//     * @param currentState the currentState to set
//     */
//    public void setCurrentState(final Optional<GameState> currentState) {
//        this.currentState = currentState;
//    }

    private void changeState(final GameState newState) {
        this.currentState = Optional.of(newState);
        newState.runState();
    }
}
