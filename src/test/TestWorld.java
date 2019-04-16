package test;

import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

import org.junit.Assert;
import org.junit.Test;

import game.object.Solidity;
import game.objects.blocks.Block;
import game.objects.blocks.Door;
import game.objects.blocks.PickableObject;
import game.theme.ThemeImpl;
import game.utilities.GameTimer;
import game.utilities.Position;
import game.world.World;
import game.world.WorldImpl;

/**
 * Tests the correct implementation of the world.
 */
public class TestWorld {

    /**
     * Tests the correct implementation of tiles in the world.
     */
    @Test(expected = UnsupportedOperationException.class)
    public void testTiles() {
        try {
            final World world = new WorldImpl(new ThemeImpl("/ZeldaTheme"), null);
            final Set<Block> blockSet = world.getBlocks();
            final List<Block> blockList = new LinkedList<>(blockSet);
            final Position blockPosition = new Position(blockList.get(0).getPosition());
            blockPosition.setX(blockPosition.getX() + 100);
            blockPosition.setY(blockPosition.getY() + 100);
            Assert.assertNotEquals(blockPosition.getX(), blockList.get(0).getPosition().getX(), 0);
            Assert.assertNotEquals(blockPosition.getY(), blockList.get(0).getPosition().getY(), 0);
            blockSet.remove(blockList.get(0));
            final Position playerPosition = world.getPlayer().getPosition();
            playerPosition.setX(playerPosition.getX() + 100);
            playerPosition.setY(playerPosition.getY() + 100);
            Assert.assertEquals(world.getPlayer().getPosition().getX(), playerPosition.getX(), 0);
            Assert.assertEquals(world.getPlayer().getPosition().getY(), playerPosition.getY(), 0);
            final Optional<PickableObject> key = world.getKey();
            Assert.assertTrue(blockSet.stream()
                                      .filter(b -> b.isBreakable() == Solidity.BREAKABLE)
                                      .filter(b -> b.getPosition().equals(key.get().getPosition()))
                                      .findAny().isPresent());
            Assert.assertFalse(blockSet.stream()
                                       .filter(b -> b.isBreakable() == Solidity.UNBREAKABLE)
                                       .filter(b -> b.getPosition().equals(key.get().getPosition()))
                                       .findAny().isPresent());
            final Door door = world.getDoor();
            Assert.assertTrue(blockSet.stream()
                                      .filter(b -> b.isBreakable() == Solidity.BREAKABLE)
                                      .filter(b -> b.getPosition().equals(door.getPosition()))
                                      .findAny().isPresent());
            Assert.assertFalse(blockSet.stream()
                                       .filter(b -> b.isBreakable() == Solidity.UNBREAKABLE)
                                       .filter(b -> b.getPosition().equals(door.getPosition()))
                                       .findAny().isPresent());
            Assert.assertFalse(world.getFreePosition().stream()
                                                     .filter(p -> blockSet.stream()
                                                                          .filter(b -> b.getPosition().equals(p))
                                                                          .findAny()
                                                                          .isPresent())
                                                     .findAny()
                                                     .isPresent());
            final Block block = blockList.remove(0);
            world.removeObject(block);
            Assert.assertTrue(world.getFreePosition().stream()
                                                     .filter(p -> p.equals(block.getPosition()))
                                                     .findAny()
                                                     .isPresent());
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }

    /**
     * Tests the timer used in the world.
     */
    @Test
    public void testTimer() {
        final GameTimer timer = new GameTimer();
        Assert.assertTrue(timer.isStopped());
        Assert.assertTrue(timer.getTimeMillis() == 0);
        timer.start();
        long time = System.currentTimeMillis();
        Assert.assertFalse(timer.isStopped());
        timer.start();
        Assert.assertFalse(timer.isStopped());
        timer.stop();
        time = System.currentTimeMillis() - time;
        Assert.assertTrue(timer.isStopped());
        Assert.assertEquals(timer.getTimeMillis(), time);
        timer.stop();
        Assert.assertTrue(timer.isStopped());
    }
}
