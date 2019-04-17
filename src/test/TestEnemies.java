package test;


import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

import org.junit.Assert;
import org.junit.Test;

import game.engine.GameEngineImpl;
import game.graphics.SpriteSheet;
import game.input.RandomInputComponent;
import game.input.graph.Graph;
import game.input.graph.GraphImpl;
import game.objects.blocks.Block;
import game.objects.blocks.Bomb;
import game.objects.entities.BalloomEnemy;
import game.objects.entities.GhostEnemy;
import game.objects.entities.SmartEnemy;
import game.physics.Direction;
import game.theme.Theme;
import game.theme.ThemeImpl;
import game.utilities.Position;
import game.world.World;
import game.world.WorldImpl;

/**
 * Tests principal features of enemies.
 */
public class TestEnemies {

    private static final int SECOND = 1000;
    private static final int FPS = GameEngineImpl.FPS;
    private static final int BALLOOM_DISTANCE = 2;
    private static final int GAME_SCALE = SpriteSheet.SPRITE_SIZE_IN_GAME;
    private static final int GHOST_ENEMY_NEW_X_COORDINATE = 5;
    private static final int SMART_ENEMY_NEW_X_COORDINATE = 2;
    private static final double SMART_ENEMY_NEW_Y_COORDINATE = 1.6;

    /**
     * Test graph implementation for Smart Enemy.
     */
    @Test
    public void testGraph() {
        //Graph initialization
        final Graph graph = new GraphImpl();
        //Add node test
        Assert.assertFalse(graph.containsNode(new Position(0, 0)));
        graph.addNode(new Position(0, 0));
        graph.addNode(new Position(0, 1 * GAME_SCALE));
        graph.addNode(new Position(0, 2 * GAME_SCALE));
        graph.addNode(new Position(0, 3 * GAME_SCALE));
        graph.addNode(new Position(1 * GAME_SCALE, 1 * GAME_SCALE));
        //Contain node test
        Assert.assertTrue(graph.containsNode(new Position(0, 0)));
        Assert.assertTrue(graph.containsNode(new Position(0, 1 * GAME_SCALE)));
        Assert.assertTrue(graph.containsNode(new Position(0, 2 * GAME_SCALE)));
        Assert.assertTrue(graph.containsNode(new Position(1 * GAME_SCALE, 1 * GAME_SCALE)));
        //Path find test and add edge test
        graph.addEdge(new Position(0, 0), new Position(0, 1 * GAME_SCALE), Direction.UP);
        graph.addEdge(new Position(0, 1 * GAME_SCALE), new Position(0, 2 * GAME_SCALE), Direction.UP);
        Assert.assertFalse(graph.search(new Position(0, 0 * GAME_SCALE),
                                        new Position(0, 2 * GAME_SCALE)).isEmpty());
        final List<Direction> directions = new ArrayList<>();
        directions.addAll(Arrays.asList(Direction.UP, Direction.UP));
        Assert.assertEquals(directions, graph.search(new Position(0, 0 * GAME_SCALE),
                                                     new Position(0, 2 * GAME_SCALE)));
        directions.clear();
        graph.addEdge(new Position(0, 1 * GAME_SCALE),
                      new Position(1 * GAME_SCALE, 1 * GAME_SCALE), Direction.RIGHT);
        directions.addAll(Arrays.asList(Direction.UP, Direction.RIGHT));
        Assert.assertEquals(directions, graph.search(new Position(0, 0),
                                                     new Position(1 * GAME_SCALE, 1 * GAME_SCALE)));
    }

    /**
     * Test enemy movement.
     */
    @Test
    public void testEnemiesBehaviour() {
        //Enemy move test.
        final BalloomEnemy balloom = new BalloomEnemy(new Position(1 * GAME_SCALE, 1 * GAME_SCALE), null, null, null);
        final double distance = (BALLOOM_DISTANCE * GAME_SCALE) * FPS;
        final RandomInputComponent randComponent = new RandomInputComponent(balloom, distance);
        final Position previousPos = new Position(balloom.getPosition());
        randComponent.createCommand(Direction.RIGHT, distance);
        randComponent.processInput();
        balloom.getPhysics().move(SECOND);
        Assert.assertEquals(balloom.getPosition(), new Position(previousPos.getX() + 2 * GAME_SCALE, previousPos.getY()));
    }

    /**
     * Test interactions enemies - environment.
     * @throws LineUnavailableException
     * @throws IOException
     * @throws UnsupportedAudioFileException
     */
    @Test
    public void testEnemyCollision() throws UnsupportedAudioFileException, IOException, LineUnavailableException {
        //World initialization
        final Theme theme = new ThemeImpl("/ZeldaTheme");
        final World world = new WorldImpl(theme, null);
        world.getGraphicComponent().dispose();
        //Game Objects initialization
        final Bomb bomb = new Bomb(new Position(2 * GAME_SCALE, 2 * GAME_SCALE), null, world);
        final Block safeBlock = world.getBlocks()
                                     .stream()
                                     .filter(p -> p.getPosition()
                                                   .equals(new Position(3 * GAME_SCALE,
                                                                       1 * GAME_SCALE)))
                                     .findFirst()
                                     .get();
        //Collision test
        final GhostEnemy ghostEnemy = new GhostEnemy(new Position(1.4 * GAME_SCALE, 1 * GAME_SCALE), null, null, null);
        final SmartEnemy smartEnemy = new SmartEnemy(new Position(5 * GAME_SCALE, 1 * GAME_SCALE), null, null, null);
        final BalloomEnemy balloomEnemy = new BalloomEnemy(new Position(2.6 * GAME_SCALE, 1.8 * GAME_SCALE), null, null, null);
        Assert.assertTrue(ghostEnemy.getPhysics().checkGenericCollision(world.getPlayer()));
        ghostEnemy.getPosition().setX(GHOST_ENEMY_NEW_X_COORDINATE * GAME_SCALE);
        Assert.assertFalse(ghostEnemy.getPhysics().checkGenericCollision(world.getPlayer()));
        Assert.assertFalse(smartEnemy.getPhysics().checkGenericCollision(safeBlock));
        Assert.assertFalse(smartEnemy.getPhysics().checkGenericCollision(bomb));
        Assert.assertTrue(balloomEnemy.getPhysics().checkGenericCollision(bomb));
        smartEnemy.getPosition().setX(SMART_ENEMY_NEW_X_COORDINATE * GAME_SCALE);
        smartEnemy.getPosition().setY(SMART_ENEMY_NEW_Y_COORDINATE * GAME_SCALE);
        Assert.assertTrue(smartEnemy.getPhysics().checkGenericCollision(bomb));
        balloomEnemy.getPosition().setY(1 * GAME_SCALE);
        Assert.assertTrue(balloomEnemy.getPhysics().checkGenericCollision(safeBlock));
    }
}
