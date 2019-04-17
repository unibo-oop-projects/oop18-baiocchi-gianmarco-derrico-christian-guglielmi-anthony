package sounds;

/**
 * It represents a sound.
 */
public interface Sound {

    /**
     * It plays a sound if it's stopped.
     */
    void play();

    /**
     * It stops a sound.
     */
    void stop();

    /**
     * Gets the sound state.
     *
     * @return true if sound is playing, otherwise false
     */
    boolean isPlaying();

}
