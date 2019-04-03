package graphics;

import java.awt.Canvas;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferStrategy;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import game.theme.Theme;
import model.World;
import model.WorldImpl;
import utilities.Position;

/**
 * This class manage the graphic component of the world.
 */
public class WorldGraphicComponent extends Canvas {

    /**
     * 
     */
    private static final long serialVersionUID = 1L;
    private final World world;
    private final Sprite grassSprite;

    /**
     * Constructor.
     * @param world : the link to the world containers
     * @param theme : the theme of the sprites
     */
    public WorldGraphicComponent(final World world, final Theme theme) {
        super();
        this.world = world;
        this.grassSprite = theme.getSprites().getFloorSprite();
    }

    /**
     * does the rendering of all game objects that are in world.
     */
    public void render() {
        final BufferStrategy bs = this.getBufferStrategy();
        if (bs == null) {
            this.createBufferStrategy(3);
            return;
        }
        final Graphics2D g = (Graphics2D) bs.getDrawGraphics();
        this.renderGrass(g);
        this.renderAllObjects(g);
        g.dispose();
        bs.show();
    }

    private void renderAllObjects(final Graphics2D g) {
        this.world.getAllGameObjects().forEach(o -> o.render(g));
    }


    private void renderGrass(final Graphics2D g) {
        IntStream.range(WorldImpl.LOWER_BOUND, WorldImpl.UPPER_BOUND)
                 .mapToObj(x -> IntStream.range(WorldImpl.LOWER_BOUND, WorldImpl.UPPER_BOUND)
                                         .mapToObj(y -> new Position(x, y))
                                         .collect(Collectors.toSet()))
                 .forEach(s -> s.forEach(p -> g.drawImage(this.grassSprite.getBufferedImage(), 
                                                 AffineTransform.getTranslateInstance(p.getX(), p.getY()), null)));
    }
}
