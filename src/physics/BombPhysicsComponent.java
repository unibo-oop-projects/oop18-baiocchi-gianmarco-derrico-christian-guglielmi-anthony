package physics;

import java.util.Set;

import model.AbstractStillObject;
import model.GameObject;
import model.World;

/**
 * 
 *
 */
public class BombPhysicsComponent extends AbstractPhysicsComponent {

//    private static final String FLAME_SPRITE_PATH = ""; 
    /**
     * 
     * @param entity 
     */
    public BombPhysicsComponent(final GameObject entity) {
        super(entity);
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
//        final double xPosition = this.getObject().getPosition().getX();
//        final double yPosition = this.getObject().getPosition().getY();
//        world.addFlame(new Flame(new Position(this.getObject().getPosition()), new FlameSprites(new SpriteSheet(FLAME_SPRITE_PATH))));
//        if(!checkGenericCollision((GameObject) world.getBlocks())) {
//            world.addFlame(new Flame(new Position(bombPosition.getX() + SpriteSheet.SPRITE_SIZE_IN_GAME, bombPosition.getY()), new FlameSprites(new SpriteSheet(FLAME_SPRITE_PATH))));s
//        }
        world.removeObject(this.getObject());
    }
}
