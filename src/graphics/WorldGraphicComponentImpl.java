package graphics;

import java.awt.Canvas;
import java.awt.Dimension;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferStrategy;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import javax.swing.JPanel;

import game.theme.Theme;
import input.KeyInput;
import menu.components.GameInfoRunningPanel;
import model.World;
import utilities.FrameSizeUtils;
import utilities.Position;

/**
 * This class manage the graphic component of the world.
 */
public class WorldGraphicComponentImpl extends Canvas implements WorldGraphicComponent {

    /**
     *
     */
    public static final int CANVAS_SIZE = FrameSizeUtils.NUM_TILES * SpriteSheet.SPRITE_SIZE_IN_GAME;
    private static final long serialVersionUID = 1L;
    private final World world;
    private final GameInfoRunningPanel infoPanel;
    private final Sprite grassSprite;
    private final Sprite unbreakableBlock;

    /**
     * Constructor.
     * @param world : the link to the world containers
     * @param theme : the theme of the sprites
     */
    public WorldGraphicComponentImpl(final World world, final Theme theme) {
        super();
        this.world = world;
        this.infoPanel = new GameInfoRunningPanel();
        this.grassSprite = theme.getSprites().getFloorSprite();
        this.unbreakableBlock = theme.getSprites().getWallSprite();
        super.setPreferredSize(new Dimension(CANVAS_SIZE, CANVAS_SIZE));
        super.addKeyListener(new KeyInput(world.getPlayer(), world.getGameContext()));
    }

    /**
     * does the rendering of all game objects that are in world.
     */
    @Override
    public void render() {
        final BufferStrategy bs = this.getBufferStrategy();
        if (bs == null) {
            this.createBufferStrategy(3);
            return;
        }
        final Graphics2D g = (Graphics2D) bs.getDrawGraphics();
        this.renderGrass(g);
        this.renderPerimeterBlocks(g);
        this.renderAllObjects(g);
        this.infoPanel.setTimerText(this.world.getGameTimer().toString());
        this.infoPanel.setPoints(this.world.getPlayerScore().getScore());
        if (!this.world.getKey().isPresent()) {
            this.infoPanel.setKeyTook();
        }
        g.dispose();
        bs.show();
    }

    /**
     * {@inheritDoc}
     */
    public JPanel getInfoPanel() {
        return this.infoPanel;
    }

    /**
     * Does the rendering of all game objects.
     * @param g : the component that draws the images
     */
    private void renderAllObjects(final Graphics2D g) {
        this.world.getAllGameObjects().forEach(o -> o.render(g));
    }

    /**
     * Does the rendering of the grass.
     * @param g : the component that draws the images
     */
    private void renderGrass(final Graphics2D g) {
        IntStream.range(0, FrameSizeUtils.NUM_TILES)
                 .mapToObj(x -> IntStream.range(0, FrameSizeUtils.NUM_TILES)
                                         .mapToObj(y -> new Position(x * SpriteSheet.SPRITE_SIZE_IN_GAME,
                                                                     y * SpriteSheet.SPRITE_SIZE_IN_GAME))
                                         .collect(Collectors.toSet()))
                 .forEach(s -> s.forEach(p -> g.drawImage(this.grassSprite.getImage(),
                                                 AffineTransform.getTranslateInstance(p.getX(), p.getY()), null)));
    }

    /**
     * Does the rendering of the perimetric blocks.
     * @param g : the component that draws the images
     */
    private void renderPerimeterBlocks(final Graphics2D g) {
        this.leftBound(g);
        this.topBound(g);
        this.lowerBound(g);
        this.rightBound(g);
    }

    private void leftBound(final Graphics2D g) {
        IntStream.of(0)
                 .mapToObj(x -> IntStream.range(0, FrameSizeUtils.NUM_TILES)
                                         .mapToObj(y -> new Position(x * SpriteSheet.SPRITE_SIZE_IN_GAME,
                                                                     y * SpriteSheet.SPRITE_SIZE_IN_GAME))
                                         .collect(Collectors.toSet()))
                 .forEach(s -> s.forEach(p -> g.drawImage(this.unbreakableBlock.getImage(),
                                                 AffineTransform.getTranslateInstance(p.getX(), p.getY()), null)));
    }

    private void rightBound(final Graphics2D g) {
        IntStream.of(FrameSizeUtils.NUM_TILES - 1)
                 .mapToObj(x -> IntStream.range(0, FrameSizeUtils.NUM_TILES - 1)
                                         .mapToObj(y -> new Position(x * SpriteSheet.SPRITE_SIZE_IN_GAME,
                                                                     y * SpriteSheet.SPRITE_SIZE_IN_GAME))
                                         .collect(Collectors.toSet()))
                 .forEach(s -> s.forEach(p -> g.drawImage(this.unbreakableBlock.getImage(),
                                                 AffineTransform.getTranslateInstance(p.getX(), p.getY()), null)));
    }

    private void topBound(final Graphics2D g) {
        IntStream.of(0)
                 .mapToObj(y -> IntStream.range(0, FrameSizeUtils.NUM_TILES)
                                         .mapToObj(x -> new Position(x * SpriteSheet.SPRITE_SIZE_IN_GAME,
                                                                     y * SpriteSheet.SPRITE_SIZE_IN_GAME))
                                         .collect(Collectors.toSet()))
                 .forEach(s -> s.forEach(p -> g.drawImage(this.unbreakableBlock.getImage(),
                                                 AffineTransform.getTranslateInstance(p.getX(), p.getY()), null)));
    }

    private void lowerBound(final Graphics2D g) {
        IntStream.of(FrameSizeUtils.NUM_TILES - 1)
                 .mapToObj(y -> IntStream.range(0, FrameSizeUtils.NUM_TILES)
                                         .mapToObj(x -> new Position(x * SpriteSheet.SPRITE_SIZE_IN_GAME,
                                                                     y * SpriteSheet.SPRITE_SIZE_IN_GAME))
                                         .collect(Collectors.toSet()))
                 .forEach(s -> s.forEach(p -> g.drawImage(this.unbreakableBlock.getImage(),
                                         AffineTransform.getTranslateInstance(p.getX(), p.getY()), null)));
    }
}
