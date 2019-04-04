package graphics;

import game.engine.GameEngineImpl;

/**
 * Abstract class to manage bomb and flames animations.
 */
public abstract class AbstractFlameBombGraphicsComponent {

    private static final int FRAME_DELAY = Math.round(GameEngineImpl.FPS / 15);

    private int frame;
    private int updateFrame;

    /**
     * Initializes frame index and updateFrame index.
     */
    public AbstractFlameBombGraphicsComponent() {
        this.frame = 0;
        this.updateFrame = 0;
    }

    /**
     * Calculates next index frame to show.
     */
    protected void nextFrame() {
        this.updateFrame++;
        if (this.updateFrame % FRAME_DELAY == 0) {
            this.frame++;
        }
        this.resetFrameCounter();
    }

    /**
     * Gets current index frame.
     * @return index frame
     */
    protected int getFrame() {
        return this.frame;
    }

    /**
     * Sets a new value for the updateFrame.
     * @param newUpdateFrame to set on it
     */
    protected void setUpdateFrame(final int newUpdateFrame) {
        this.updateFrame = newUpdateFrame;
    }

    /**
     * Gets index updateFrame value.
     * @return index updateFrame
     */
    protected int getUpdateFrame() {
        return this.updateFrame;
    }

    /**
     * Resets the updateFrame counter.
     */
    protected abstract void resetFrameCounter();
}
