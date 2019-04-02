package game.state;

import menu.windows.ThemeMenu;

/**
 * Game state that launches the choosing theme men.
 */
public class ChooseThemeState implements GameState {

    /**
     * {@inheritDoc}
     */
    @Override
    public void runState() {
        new ThemeMenu();
    }
}
