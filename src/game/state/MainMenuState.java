package game.state;

import menu.windows.GameMenuMain;

/**
 * The game state that's run main menu.
 */
public class MainMenuState implements GameState {

    private final GameMenuMain mainMenu;

    /**
     * Creates a MainMenuState.
     * @param gameContext the game context handler.
     */
    public MainMenuState(final GameContext gameContext) {
        this.mainMenu = new GameMenuMain(gameContext);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void runState() {
        this.mainMenu.setVisible(true);
    }
    /**
     * {@inheritDoc}
     */
    @Override
    public void closeFrameState() {
        this.mainMenu.dispose();
    }
}
