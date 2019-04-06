package game.theme;

import java.io.IOException;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

import sounds.Sound;
import sounds.SoundImpl;

/**
 * Class to store and get any sound.
 */
public class SoundsManager {

    private Sound explosion;
    private Sound walking;
    private Sound music;
    private Sound door;


    /**
     * Constructor and initializer of all sounds.
     * @param folder : theme folder where to take the sounds
     * @throws UnsupportedAudioFileException : wrong audio file format
     * @throws IOException : problem during input/output
     * @throws LineUnavailableException : audio line can't be opened because it is unavailable
     */
    public SoundsManager(final String folder) {
        try {
            this.explosion = new SoundImpl("/explosion.wav");
            this.walking = new SoundImpl("/running.wav");
            this.music = new SoundImpl(folder + "/music.wav");
            this.door = new SoundImpl("/door.wav");
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }

    /**
     * Getter for walking sound.
     * @return walking sound
     */
    public Sound getWalkingSound() {
        return this.walking;
    }

    /**
     * Getter for music in game.
     * @return music sound
     */
    public Sound getMusicSound() {
        return this.music;
    }

    /**
     * Getter for opening door sound.
     * @return opening door sound
     */
    public Sound getDoorSound() {
        return this.door;
    }

    /**
     * Getter for explosion sound.
     * @return explosion sound
     */
    public Sound getExplosionSound() {
        return this.explosion;
    }
}
