package game.state;

import java.io.IOException;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

import game.engine.GameEngine;
import game.engine.GameEngineImpl;
import game.theme.Theme;
import game.theme.ThemeImpl;
import menu.windows.GameRunning;
import model.World;
import model.WorldImpl;

/**
 * This class manages the running state.
 */
public class RunningState implements GameState {

    private Theme theme;

    /**
     * Constructor.
     * @param folder : the directory where there is the theme
     */
    public RunningState(final String folder) {
        try {
            this.theme = new ThemeImpl(folder);
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }
    /**
     * {@inheritDoc}
     */
    @Override
    public void runState() {
        final World world = new WorldImpl(this.theme);
        //TODO instead 1 it has to be WorldImpl.N_POWERUPS
        new GameRunning(world.getCanvas(), 1);
        final GameEngine controller = new GameEngineImpl(world);
        controller.startLoop();
    }
}
