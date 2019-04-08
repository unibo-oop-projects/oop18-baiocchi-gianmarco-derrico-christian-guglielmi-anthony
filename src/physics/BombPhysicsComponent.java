package physics;


import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

import game.theme.FlameSprites;
import graphics.SpriteSheet;
import model.AbstractStillObject;
import model.Bomb;
import model.Flame;
import model.World;
import utilities.Position;

/**
 * 
 *
 */
public class BombPhysicsComponent extends AbstractPhysicsComponent {

    private final BlockingQueue<Flame> flames;
    private final double xPosition;
    private final double yPosition;
    private final Bomb bomb;
    /**
     * 
     * @param entity 
     */
    public BombPhysicsComponent(final Bomb entity) {
        super(entity);
        this.xPosition = this.getObject().getPosition().getX();
        this.yPosition = this.getObject().getPosition().getY();
        this.bomb = entity; 
        this.flames = new LinkedBlockingQueue<>();
    }

    @Override
    public void checkWallsCollisions(final Set<AbstractStillObject> walls) {
    }

    /**
     * Generate the bomb explosion.
     * 
     * @param world the game world. 
     */
    public void explosion(final World world) {
        final FlameSprites flameSprite =  world.getTheme().getSprites().getFlame();
        createFlame(new Position(xPosition, yPosition), flameSprite); //center
        createFlame(new Position(xPosition + SpriteSheet.SPRITE_SIZE_IN_GAME, yPosition), flameSprite); //over
        createFlame(new Position(xPosition - SpriteSheet.SPRITE_SIZE_IN_GAME, yPosition), flameSprite); //under
        createFlame(new Position(xPosition, yPosition + SpriteSheet.SPRITE_SIZE_IN_GAME), flameSprite); //right
        createFlame(new Position(xPosition, yPosition - SpriteSheet.SPRITE_SIZE_IN_GAME), flameSprite); // left
        world.addFlames(flames);
        world.removeObject(this.getObject());
    }

    private void createFlame(final Position bombPosition, final FlameSprites flameSprite) {
        this.flames.add(new Flame(bombPosition, flameSprite, this.bomb));
    }
}
