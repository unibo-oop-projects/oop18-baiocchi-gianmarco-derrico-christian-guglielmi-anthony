package model;

import java.util.Collections;
import java.util.Set;
import java.util.TreeSet;

import utilities.Position;

/**
 * This class manage the whole game world.
 */
public class WorldImpl implements World {

    private final Set<Block> blocks;
    private final Set<Position> freeTiles;
    private final Set<DynamicObject> enemies;
    private final Door door;
    private final PickableObject key;
    private final DynamicObject player;

    /**
     * Constructor.
     */
    public WorldImpl() {
        this.blocks = new TreeSet<>();
        this.freeTiles = new TreeSet<>();
        this.enemies = new TreeSet<>();
        //TODO implementation of factory those declarations are wrong
        this.door = new Door(null, null);
        this.key = new PickableObject(null, null, null);
        this.player = new Player(null, true, true);
        //TODO method to initialize the whole world
    }
    /**
     * {@inheritDoc}
     */
    @Override
    public Set<Position> getFreePosition() {
        return Collections.unmodifiableSet(this.freeTiles);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Set<GameObject> getAllGameObjects() {
        // TODO Auto-generated method stub
        return null;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Set<Block> getBlocks() {
        return Collections.unmodifiableSet(this.blocks);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Set<DynamicObject> getEnemies() {
        return Collections.unmodifiableSet(this.enemies);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public DynamicObject getPlayer() {
        return this.player;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Door getDoor() {
        return this.door;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public PickableObject getKey() {
        return this.key;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void removeObject(final GameObject object) {
        // TODO Auto-generated method stub

    }

}
