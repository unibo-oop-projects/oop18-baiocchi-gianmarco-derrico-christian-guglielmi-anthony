package game.state;

/**
 * This is a state controller. It must be used as a reference point to manage and know the current game state.
 *
 */
public class GameStateController {


    private final GameContext gameContext;

    /**
     * 
     */
    public GameStateController() {
        super();
        this.gameContext = new GameContext();
    }

    /**
     * 
     * @return the game context
     */
    public GameContext getGameContext() {
        return this.gameContext;
    }
}
