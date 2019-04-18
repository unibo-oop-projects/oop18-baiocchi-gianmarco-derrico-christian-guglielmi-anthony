package test;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

import org.junit.Assert;
import org.junit.Test;

import game.object.GameObject;
import game.objects.blocks.Bomb;
import game.objects.blocks.Flame;
import game.theme.Theme;
import game.theme.ThemeImpl;
import game.utilities.Position;
import game.world.World;
import game.world.WorldImpl;

/**
 * Tests principal features of bomb and flame.
 */
public class TestFlame {

//    private static final int GAME_SCALE = SpriteSheet.SPRITE_SIZE_IN_GAME;
//    private static final int PLAYER_POSITION_X = 59;
//    private static final int PLAYER_POSITION_Y = 89;
    private static final int FLAME_LIFETIME = 200;
    private static final int FLAME_LIFETIME_UPPER_BOUND = 250;
    private static final int FLAME_LIFETIME_LOWER_TIME = FLAME_LIFETIME - 1;
    private static final long MIN_GAMELOOP_ELAPSED_TIME = 10;
    private static final String GAME_THEME = "/ZeldaTheme";

//    /**
//     * 
//     */
//    @Test
//    public void testPositionBomb() {
//        // Position Bomb initialization
//        final Position playerPosition = new Position(PLAYER_POSITION_X, PLAYER_POSITION_Y);
//        final Position bombPosition = new Position(GAME_SCALE, GAME_SCALE * 2);
//        // X Position Bomb test
//        Assert.assertEquals((int) bombPosition.getX(), (int) playerPosition.setInTile(playerPosition).getX());
//        // Y Position Bomb test
//        Assert.assertEquals((int) bombPosition.getY(), (int) playerPosition.setInTile(playerPosition).getY());
//    }

    /**
     * Range time flame explosion test.
     * 
     * @throws LineUnavailableException 
     * @throws IOException 
     * @throws UnsupportedAudioFileException 
     * 
     */
    @Test
    public void testFlameExplosion() throws UnsupportedAudioFileException, IOException, LineUnavailableException {

        // World's initialization
        final Theme theme = new ThemeImpl(GAME_THEME);
        final World world = new WorldImpl(theme, null);
        final Bomb bomb = new Bomb(new Position(0, 0), world.getTheme().getSprites().getBomb(), world);
        final Random random = new Random();
        world.getGraphicComponent().dispose();
        world.addFlames(Arrays.asList(new Flame(new Position(0, 0), world.getTheme().getSprites().getFlame(), bomb)));
        int totalElapsedTime = 0;

        // GameLoop simulation
        while (!firstEpxlosion(totalElapsedTime) && totalElapsedTime <= FLAME_LIFETIME_UPPER_BOUND) {
            final long elapsedTimeSimulate = random.nextInt(8) + MIN_GAMELOOP_ELAPSED_TIME; // 10÷17
            totalElapsedTime += elapsedTimeSimulate;
            world.update(elapsedTimeSimulate);
            if (totalElapsedTime <= FLAME_LIFETIME_LOWER_TIME) {

                // Bomb's life time is 3 sec, so it's still running and present in queue
                final List<? extends GameObject> flameList = world.getAllGameObjects().stream()
                        .filter(f -> f instanceof Flame).collect(Collectors.toList());
                Assert.assertFalse(flameList.isEmpty());
            }
        }

        // Max Acceptable limit to explodes is 250 milliseconds.
        Assert.assertTrue(totalElapsedTime <= FLAME_LIFETIME_UPPER_BOUND);

        final List<? extends GameObject> flameList = world.getAllGameObjects().stream()
                .filter(f -> f instanceof Flame).collect(Collectors.toList());
        // at 3 sec more, bomb explodes and his relative queue is empty
        Assert.assertTrue(flameList.isEmpty());
        System.out.println(totalElapsedTime);
    }

    /*
     * If the condition occurs the flame should be burned. In this way I can verify
     * that the first chance the bomb has to explode really explodes, making the
     * test as true as possible.
     */
    private boolean firstEpxlosion(final int totalElapsedTime) {
        return totalElapsedTime >= FLAME_LIFETIME && totalElapsedTime <= FLAME_LIFETIME_UPPER_BOUND;
    }

}
