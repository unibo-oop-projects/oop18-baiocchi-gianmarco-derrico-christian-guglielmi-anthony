package game.state;

import javax.swing.JFrame;

import menu.windows.GameMenuPause;

/**
 * The {@link GameState} that that's run the {@link GameMenuPause}.
 */
public class PauseState implements GameState {

    private final JFrame gameMenuPause;
    private final RunningState running;

    /**
     * Creates a {@code PauseState}.
     * 
     * @param running previous {@link RunningState}.
     */
    public PauseState(final GameState running) {
        if (running instanceof RunningState) {
            this.running = (RunningState) running;
        } else {
            throw new ClassCastException();
        }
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
