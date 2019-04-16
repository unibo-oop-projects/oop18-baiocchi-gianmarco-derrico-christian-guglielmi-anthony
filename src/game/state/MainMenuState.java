package game.state;

import menu.components.AbstractGameFrame;
import menu.windows.GameMenuMain;

/**
 * The {@link GameState} that's run {@link GameMenuMain}.
 */
public class MainMenuState implements GameState {

    private final AbstractGameFrame mainMenu;

    /**
     * Creates a {@code MainMenuState}.
     * @param gameContext the {@link GameContext} handler.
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
