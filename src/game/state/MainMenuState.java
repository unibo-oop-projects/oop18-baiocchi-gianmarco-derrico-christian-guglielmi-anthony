package game.state;

import menu.windows.GameMenuMain;

/**
 * The game state that's run main menu.
 */
public class MainMenuState implements GameState {

    private final GameMenuMain mainMenu;

    /**
     * Creates a MainMenuState.
     */
    public MainMenuState() {
        this.mainMenu = new GameMenuMain();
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
