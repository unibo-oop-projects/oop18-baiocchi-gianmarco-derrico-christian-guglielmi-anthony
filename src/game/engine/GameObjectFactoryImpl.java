package game.engine;

import game.theme.Theme;
import model.BalloomEnemy;
import model.Block;
import model.Door;
import model.GhostEnemy;
import model.PickableObject;
import model.Player;
import model.SmartEnemy;
import model.Solidity;
import model.World;
import utilities.Position;

/**
 * This class models {@link GameObjectFactory}.
 */
public class GameObjectFactoryImpl implements GameObjectFactory {

    private final Theme theme;
    private static final double BALLOM_TILE_PER_SECOND = 2;
    private static final double GHOST_TILE_PER_SECOND = 1;
    private static final double SMART_TILE_PER_SECOND = 1.5;


    /**
     * Creates a factory of game object.
     * 
     * @param theme the theme of objects' sprite
     */
    public GameObjectFactoryImpl(final Theme theme) {
        this.theme = theme;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Player createPlayer(final Position position, final World world) {
        return new Player(new Position(position), Solidity.BREAKABLE, this.theme.getSprites().getPlayerSprite(), world);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public BalloomEnemy createBalloomEnemy(final Position position, final World world) {
        return new BalloomEnemy(new Position(position), Solidity.BREAKABLE, world, BALLOM_TILE_PER_SECOND, this.theme.getSprites().getEnemySprite());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public GhostEnemy createGhostEnemy(final Position position, final World world) {
        return new GhostEnemy(new Position(position), Solidity.BREAKABLE, world, GHOST_TILE_PER_SECOND, this.theme.getSprites().getGhost());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public SmartEnemy createSmartEnemy(final Position position, final World world) {
        return new SmartEnemy(new Position(position), Solidity.BREAKABLE, world, SMART_TILE_PER_SECOND, this.theme.getSprites().getSmartEnemy());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Block createUnbreakableBlock(final Position position) {
        return new Block(Solidity.UNBREAKABLE, new Position(position), this.theme.getSprites().getWallSprite());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Block createBreakableBlock(final Position position) {
        return new Block(Solidity.BREAKABLE, new Position(position), this.theme.getSprites().getBreakableWallSprite());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Door createDoor(final Position position) {
        return new Door(new Position(position), this.theme.getSprites().getDoorSprite(), this.theme.getSounds().getDoorSound());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public PickableObject createKey(final Position position) {
        return new PickableObject(new Position(position), player -> player.takeKey(), this.theme.getSprites().getKeySprite());
    }

}
