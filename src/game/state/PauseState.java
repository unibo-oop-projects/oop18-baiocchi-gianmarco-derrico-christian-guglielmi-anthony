package game.state;

import javax.swing.JFrame;

import menu.frame.GameMenuPause;

/**
 * This class models Game Pause State.
 * It implements {@link GameState}.
 */
public class PauseState implements GameState {

    private final JFrame gameMenuPause;
    private final RunningState running;

    /**
     * Creates {@code PauseState}.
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
