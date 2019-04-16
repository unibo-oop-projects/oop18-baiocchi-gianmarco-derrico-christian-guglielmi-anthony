package test;

import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

import org.junit.Assert;
import org.junit.Test;

import game.theme.ThemeImpl;
import model.Block;
import model.Player;
import model.World;
import model.WorldImpl;
import utilities.Position;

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
            final Position position = new Position(blockList.get(0).getPosition());
            position.setX(position.getX() + 100);
            position.setY(position.getY() + 100);
            Assert.assertNotEquals(position.getX(), blockList.get(0).getPosition().getX(), 0);
            Assert.assertNotEquals(position.getY(), blockList.get(0).getPosition().getY(), 0);
            blockSet.remove(blockList.get(0));
            final Player player = world.getPlayer();
            player.getPosition().setX(player.getPosition().getX() + 100);
            player.getPosition().setY(player.getPosition().getY() + 100);
            Assert.assertEquals(world.getPlayer().getPosition().getX(), player.getPosition().getX(), 0);
            Assert.assertEquals(world.getPlayer().getPosition().getY(), player.getPosition().getY(), 0);
        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }
}
