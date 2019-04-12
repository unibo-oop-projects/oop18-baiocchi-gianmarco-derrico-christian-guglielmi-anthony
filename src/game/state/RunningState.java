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
    private final GameRunning gameRunning;
    private final GameEngine controller;

    /**
     * Constructor.
     * @param gameContext the game context handler.
     * @param folder : the directory where there is the theme
     */
    public RunningState(final GameContext gameContext, final String folder) {
        this.theme = loadTheme(folder);
        final World world = new WorldImpl(this.theme, gameContext);
        //TODO instead 1 it has to be WorldImpl.N_POWERUPS
        this.gameRunning = new GameRunning(world.getCanvas(), 1);
        controller = new GameEngineImpl(world);
        this.controller.startLoop();
    }
    /**
     * {@inheritDoc}
     */
    @Override
    public void runState() {
        this.theme.getSounds().getMusicSound().play();
        this.controller.setUpdatable();
        this.gameRunning.setVisible(true);
        this.gameRunning.setEnabled(true);
    }

    /**
     * Closes {@link GameRunning}.
     */
    public void disposeFrame() {
        this.controller.startLoop();
        this.gameRunning.dispose();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void closeFrameState() {
        this.gameRunning.setEnabled(false);
        this.controller.unsetUpdatable();
        this.theme.getSounds().getMusicSound().stop();
    }

    private Theme loadTheme(final String folder) {
        try {
            theme = new ThemeImpl(folder);
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
        return theme;
    }

    /**
     * It stops the game cycle.
     */
    protected void stopLoop() {
        this.controller.stopLoop();
    }
}
