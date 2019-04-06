package game.theme;

import java.io.IOException;

import graphics.Sprite;
import graphics.SpriteSheet;

/**
 * Class to store any type of sprite.
 */
public class SpritesManager {

    private static final int Y_LOCATION = 1;
    private static final int WALL_X_LOCATION = 1;
    private static final int BREAKABLE_WALL_X_LOCATION = 2;
    private static final int KEY_X_LOCATION = 3;
    private static final int FLOOR_X_LOCATION = 6;
    private static final int ENEMY_Y_LOCATION = 7;
    private static final int GHOST_Y_LOCATION = 13;
    private static final int SMART_ENEMY_LOCATION = 18;

    private final Sprite wall;
    private final Sprite breakableWall;
    private final Sprite key;
    private final Sprite floor;
    private final DoorSprite door;
    private final PlayerSprites player;
    private final EnemySprites enemy;
    private final EnemySprites ghost;
    private final EnemySprites smartEnemy;
    private final BombSprites bomb;
    private final FlameSprites flame;

    /**
     * Constructor that initialize every entity sprite.
     * @param folder : folder theme
     * @throws IOException : problem during input/output
     */
    public SpritesManager(final String folder) throws IOException {
        final SpriteSheet sheet = new SpriteSheet(folder + "/spriteSheet.png");
        this.breakableWall = new Sprite(sheet, BREAKABLE_WALL_X_LOCATION, Y_LOCATION);
        this.wall = new Sprite(sheet, WALL_X_LOCATION, Y_LOCATION);
        this.key = new Sprite(sheet, KEY_X_LOCATION, Y_LOCATION);
        this.floor = new Sprite(sheet, FLOOR_X_LOCATION, Y_LOCATION);
        this.door = new DoorSprite(sheet);
        this.player = new PlayerSprites(sheet);
        this.enemy = new EnemySprites(sheet, ENEMY_Y_LOCATION);
        this.bomb = new BombSprites(sheet);
        this.flame = new FlameSprites(sheet);
        this.ghost = new EnemySprites(sheet, GHOST_Y_LOCATION);
        this.smartEnemy = new EnemySprites(sheet, SMART_ENEMY_LOCATION);
    }

    /**
     * Wall sprite getter.
     * @return wall sprite
     */
    public Sprite getWallSprite() {
        return this.wall;
    }

    /**
     * Breakable wall sprite getter.
     * @return breakable wall sprite.
     */
    public Sprite getBreakableWallSprite() {
        return this.breakableWall;
    }

    /**
     * Key sprite getter.
     * @return key sprite
     */
    public Sprite getKeySprite() {
        return this.key;
    }

    /**
     * Floor sprite getter.
     * @return floor sprite
     */
    public Sprite getFloorSprite() {
        return this.floor;
    }

    /**
     * Door sprite getter.
     * @return door sprites
     */
    public DoorSprite getDoorSprite() {
        return this.door;
    }

    /**
     * Player sprite getter.
     * @return any player sprites
     */
    public PlayerSprites getPlayerSprite() {
        return this.player;
    }

    /**
     * Enemy sprite getter.
     * @return any enemy sprites
     */
    public EnemySprites getEnemySprite() {
        return this.enemy;
    }

    /**
     * Ghost sprite getter.
     * @return any ghost sprites
     */
    public EnemySprites getGhost() {
        return this.ghost;
    }

    /**
     * Smart enemy sprite getter.
     * @return any smart enemy sprites
     */
    public EnemySprites getSmartEnemy() {
        return this.smartEnemy;
    }

    /**
     * Bomb sprite getter.
     * @return any bomb sprites
     */
    public BombSprites getBomb() {
        return this.bomb;
    }

    /**
     * Flame sprite getter.
     * @return any flame sprites
     */
    public FlameSprites getFlame() {
        return this.flame;
    }
}
