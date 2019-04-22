package game.state;

/**
 * It models the state for any {@link GameState}.
 */
public interface GameState {

    /**
     * Method that throw the implemented state.
     */
    void runState();

    /**
     * Method that close the implemented state.
     */
    void closeFrameState();

}
