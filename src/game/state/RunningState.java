package game.state;

import java.awt.Dimension;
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
 * This class manages the running state of the game.
 * It models {@link GameState}.
 */
public class RunningState implements GameState {

    private Theme theme;
    private final GameRunning gameRunning;
    private final GameEngine controller;

    /**
     * Creates a running state.
     * 
     * @param gameContext the game context handler.
     * @param folder the directory where there is the theme
     */
    public RunningState(final GameContext gameContext, final String folder) {
        this.theme = loadTheme(folder);
        final World world = new WorldImpl(this.theme, gameContext);
        this.gameRunning = new GameRunning(world.getCanvas(), world.getInfoPanel());
        controller = new GameEngineImpl(world);
        this.controller.startLoop();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void runState() {
        this.controller.setUpdatable();
        this.gameRunning.setVisible(true);
        this.gameRunning.setEnabled(true);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void closeFrameState() {
        this.theme.getSounds().getMusicSound().stop();
        this.gameRunning.setEnabled(false);
        this.controller.unsetUpdatable();
    }

    /**
     * It stops the game cycle.
     */
    protected void stopLoop() {
        this.theme.getSounds().getMusicSound().stop();
        this.gameRunning.dispose();
        this.controller.stopLoop();
    }

    /**
     * Getter to game running frame size.
     * 
     * @return the {@link GameRunning} framesize.
     */
    protected Dimension getFrameSize() {
        return this.gameRunning.getSize();
    }

    private Theme loadTheme(final String folder) {
        try {
            theme = new ThemeImpl(folder);
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
        return theme;
    }
}
