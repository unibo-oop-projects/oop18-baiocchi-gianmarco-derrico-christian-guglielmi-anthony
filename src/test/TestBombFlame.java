package test;

import static org.junit.jupiter.api.Assertions.assertAll;

import java.io.IOException;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

import org.junit.Assert;
import org.junit.Test;

import game.engine.GameEngine;
import game.engine.GameEngineImpl;
import game.graphics.SpriteSheet;
import game.objects.blocks.Bomb;
import game.theme.BombSprites;
import game.theme.Theme;
import game.theme.ThemeImpl;
import game.utilities.GameTimer;
import game.utilities.Position;
import game.world.World;
import game.world.WorldImpl;

/**
 * Tests principal features of bomb and flame.
 */
public class TestBombFlame {

    private static final int GAME_SCALE = SpriteSheet.SPRITE_SIZE_IN_GAME;
    private static final int PLAYER_POSITION_X = 59;
    private static final int PLAYER_POSITION_Y = 89;
    private static final int ELAPSED_TIME = 12;
    private static final int BOMB_LIFE_TIME = 3030;
    private static final int PREVIOUS_BOMB_LIFE_TIME = 2970;
    private static final String GAME_THEME = "/ZeldaTheme";

    /**
     * 
     */
    @Test
    public void testPositionBomb() {
        // Position Bomb initialization
        final Position playerPosition = new Position(PLAYER_POSITION_X, PLAYER_POSITION_Y);
        final Position bombPosition = new Position(GAME_SCALE, GAME_SCALE * 2);
        // X Position Bomb test
        Assert.assertEquals((int) bombPosition.getX(), (int) playerPosition.setInTile(playerPosition).getX());
        // Y Position Bomb test
        Assert.assertEquals((int) bombPosition.getY(), (int) playerPosition.setInTile(playerPosition).getY());
    }

    /**
     * @throws LineUnavailableException 
     * @throws IOException 
     * @throws UnsupportedAudioFileException 
     * @throws InterruptedException 
     * 
     */
    @Test
    public void testExplosionBomb() throws UnsupportedAudioFileException, IOException, LineUnavailableException, InterruptedException {
      //World's initialization
        final Theme theme = new ThemeImpl(GAME_THEME);
        final GameEngine gameEngine = new GameEngineImpl(theme, null);
        gameEngine.startLoop();
        final World world = gameEngine.getWorld();
        //World graphic component closed
        world.getGraphicComponent().setVisible(false);
        world.getTheme().getSounds().getExplosionSound().play();
        world.addBomb(new Bomb(new Position(0, 0), world.getTheme().getSprites().getBomb(), world));
        Thread.sleep(PREVIOUS_BOMB_LIFE_TIME);
        gameEngine.unsetUpdatable();
        Assert.assertFalse(world.getBombs().isEmpty());
        gameEngine.setUpdatable();
        Thread.sleep(BOMB_LIFE_TIME - PREVIOUS_BOMB_LIFE_TIME);
        gameEngine.stopLoop();
        Assert.assertTrue(world.getBombs().isEmpty());
    }

}
