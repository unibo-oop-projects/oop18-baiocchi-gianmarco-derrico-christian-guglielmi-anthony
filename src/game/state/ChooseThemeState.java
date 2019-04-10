package game.state;

import menu.windows.ThemeMenu;

/**
 * Game state that launches the choosing theme men.
 */
public class ChooseThemeState implements GameState {

    private final ThemeMenu themeMenu;

    /**
     * Creates a ChooseThemeState.
     * @param gameContext the game context handler. 
     */
    public ChooseThemeState(final GameContext gameContext) {
        super();
        this.themeMenu = new ThemeMenu(gameContext);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void runState() {
        this.themeMenu.setVisible(true);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void closeFrameState() {
        this.themeMenu.dispose();
    }
}
