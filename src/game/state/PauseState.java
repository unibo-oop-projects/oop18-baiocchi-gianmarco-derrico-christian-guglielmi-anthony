package game.state;

import menu.components.GameFrameImpl;
import menu.windows.GameMenuPause;

/**
 * This class models the Pause State of the game.
 */
public class PauseState implements GameState {

    private final GameFrameImpl gameMenuPause;
    private final RunningState running;

    /**
     * Builds PauseState.
     * @param running previous running state.
     */
    public PauseState(final GameState running) {
        this.running = (RunningState) running;
        this.gameMenuPause = new GameMenuPause(this, this.running.getFrameSize());
    }

    /**
     * {@inheritDoc}.
     */
    @Override
    public void runState() {
        this.gameMenuPause.setVisible(true);
        this.running.closeFrameState();
    }

    /**
     * {@inheritDoc}.
     */
    @Override
    public void closeFrameState() {
        this.running.runState();
        this.gameMenuPause.dispose();
    }

}
