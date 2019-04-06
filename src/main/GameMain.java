package main;

import game.state.GameStateController;

/**
 * This class contains the main method. This is the launcher class for Bomberman game.
 * It initializes the {@link MainMenuState}.
 */
public final class GameMain {

    /**
     */
    public static final GameStateController GAME_STATE = new GameStateController(); 

    private GameMain() {
    }

    /**
     * The launcher for the application.
     * 
     * @param args not used
     */
    public static void main(final String... args) {
        GAME_STATE.getGameContext().getMainMenu().runState();
    }
}
