package model;

import java.awt.Canvas;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import game.engine.GameObjectFactory;
import game.engine.GameObjectFactoryImpl;
import game.maps.MapGenerator;
import game.maps.MapGeneratorImpl;
import game.state.GameContext;
import game.theme.Theme;
import graphics.SpriteSheet;
import graphics.WorldGraphicComponentImpl;
import physics.Direction;
import utilities.FrameSizeUtils;
import utilities.Graph;
import utilities.GraphImpl;
import utilities.Position;

/**
 * This class manage the whole game world.
 */
public class WorldImpl implements World {

    /**
     *
     */
    public static final int LOWER_BOUND = 1;
    /**
     *
     */
    public static final int UPPER_BOUND = FrameSizeUtils.NUM_TILES - 1;
    private static final int START_SAFE_ZONE = LOWER_BOUND;
    private static final int END_SAFE_ZONE = 3;
    private static final int MAX_BREAKABLE_BLOCKS = FrameSizeUtils.NUM_TILES * 4;
    private static final int MIN_BREAKABLE_BLOCKS = FrameSizeUtils.NUM_TILES * 2;
    private static final int N_GHOST_ENEMY = 2;
    private static final int N_BALLOM_ENEMY = 2;
    private static final int N_SMART_ENEMY = 2;
    private static final int N_ENEMIES = N_GHOST_ENEMY + N_BALLOM_ENEMY + N_SMART_ENEMY;
    private static final int N_BOMBS = 5;
    private final Theme theme;
    private final GameObjectFactory factory;
    private final MapGenerator map;
    private final Set<Block> blocks;
    private final Set<Position> freeTiles;
    private final Set<DynamicObject> enemies;
    private final BlockingQueue<Bomb> bombs;
    private final BlockingQueue<Flame> flames;
    private Door door;
    private final Set<PickableObject> pickableObjects;
    private Optional<PickableObject> key;
    private Player player;
    private final WorldGraphicComponentImpl graphicComponent;
    private final GameContext gameContext;

    /**
     * Constructor.
     * @param theme : the theme of the sprites
     * @param gameContext the game context handler.
     */
    public WorldImpl(final Theme theme, final GameContext gameContext) {
        this.theme = theme;
        this.gameContext = gameContext;
        this.factory = new GameObjectFactoryImpl(this.theme);
        this.map = new MapGeneratorImpl(this.factory);
        this.blocks = new HashSet<>();
        this.freeTiles = new HashSet<>();
        this.enemies = new HashSet<>();
        this.bombs = new ArrayBlockingQueue<>(N_BOMBS);
        this.flames = new LinkedBlockingQueue<>();
        this.pickableObjects = new HashSet<>();
        this.createLevel();
        this.graphicComponent = new WorldGraphicComponentImpl(this, this.theme);
    }

    private void createLevel() {
        this.initializeFreePositions();
        this.initializeUnbreakableBlocks();
        this.initializeBreakableBlocks();
        this.initializeKey();
        this.initializeDoor();
        this.initializePlayer();
        this.initilizeEnemies();
    }

    /**
     * Initializations of free tiles.
     */
    private void initializeFreePositions() {
        this.map.getFreePositions().forEach(p -> this.freeTiles.add(p));
    }

    /**
     * Initializations of unbreakable blocks.
     */
    private void initializeUnbreakableBlocks() {
        this.map.getRandomUnbreakableBlocksLayout().forEach(b -> this.blocks.add(b));
        this.freeTiles.removeAll(this.blocks.stream()
                                            .map(b -> b.getPosition())
                                            .collect(Collectors.toSet()));
    }

    /**
     * Initializations of breakable blocks.
     */
    private void initializeBreakableBlocks() {
        final Random r = new Random();
        final int nBreakableBlocks = r.nextInt(MAX_BREAKABLE_BLOCKS - MIN_BREAKABLE_BLOCKS) + MIN_BREAKABLE_BLOCKS;
        final Set<Block> breakableBlocks = IntStream.range(0, nBreakableBlocks)
                                                    .mapToObj(i -> r.nextInt(this.freeTiles.size()
                                                                    - this.getSafeZone().size()))
                                                    .map(i -> this.factory.createBreakableBlock(
                                                                   this.freeTiles.stream()
                                                                                 .filter(p ->
                                                                                         !this.getSafeZone()
                                                                                              .stream()
                                                                                              .filter(q ->
                                                                                                      q.compareTo(p))
                                                                                              .findFirst()
                                                                                              .isPresent())
                                                                                 .collect(Collectors.toList())
                                                                                 .get(i)))
                                                    .collect(Collectors.toSet());
        this.blocks.addAll(breakableBlocks);
        this.freeTiles.removeAll(breakableBlocks.stream()
                                                .map(b -> b.getPosition())
                                                .collect(Collectors.toSet()));
    }

    /**
     * Initialization of the key.
     */
    private void initializeKey() {
        final Random r = new Random();
        this.key = Optional.of(this.factory.createKey(this.getBlocks().stream()
                                                                      .filter(b -> b.isBreakable())
                                                                      .collect(Collectors.toList())
                                                                      .get(r.nextInt(this.blocks.stream()
                                                                                                .filter(b -> b.isBreakable())
                                                                                                .collect(Collectors.toSet())
                                                                                                .size()))
                                                                      .getPosition()));
        this.pickableObjects.add(this.key.get());
    }

    /**
     * Initialization of the door.
     */
    private void initializeDoor() {
        final Random r = new Random();
        final List<Position> freeBreakableBlocks = this.getBlocks().stream()
                                                                   .filter(b -> b.isBreakable())
                                                                   .map(b -> b.getPosition())
                                                                   .filter(p ->
                                                                           !this.pickableObjects.stream()
                                                                                           .map(o -> o.getPosition())
                                                                                           .filter(o -> o.compareTo(p))
                                                                                           .findAny().isPresent())
                                                                   .collect(Collectors.toList());
        this.door = this.factory.createDoor(freeBreakableBlocks.get(r.nextInt(freeBreakableBlocks.size())));
    }

    /**
     * Initialization of the player.
     */
    private void initializePlayer() {
        this.player = this.factory.createPlayer(
                                    new Position(START_SAFE_ZONE * SpriteSheet.SPRITE_SIZE_IN_GAME,
                                                 START_SAFE_ZONE * SpriteSheet.SPRITE_SIZE_IN_GAME), this);
    }

    /**
     * Initializations of enemies.
     */
    private void initilizeEnemies() {
        final Random r = new Random();
        final Set<Integer> positions = IntStream.range(0, N_ENEMIES)
                                                 .mapToObj(n -> r.nextInt(this.freeTiles.size() - this.getSafeZone().size()))
                                                 .collect(Collectors.toSet());
        final Set<DynamicObject> ballomEnemies = positions.stream()
                                                          .limit(N_GHOST_ENEMY)
                                                          .map(i -> this.factory.createGhostEnemy(
                                                                              this.freeTiles.stream()
                                                                                            .filter(p ->
                                                                                                !this.getSafeZone().stream()
                                                                                                           .filter(q -> q.compareTo(p))
                                                                                                           .findFirst().isPresent())
                                                                                             .collect(Collectors.toList())
                                                                                             .get(i), this))
                                                          .collect(Collectors.toSet());
        ballomEnemies.addAll(positions.stream()
                                      .skip(N_BALLOM_ENEMY)
                                      .map(i -> this.factory.createBalloomEnemy(
                                                          this.freeTiles.stream()
                                                                        .filter(p ->
                                                                            !this.getSafeZone().stream()
                                                                                       .filter(q -> q.compareTo(p))
                                                                                       .findFirst().isPresent())
                                                                         .collect(Collectors.toList())
                                                                         .get(i), this))
                                      .collect(Collectors.toSet()));
        ballomEnemies.addAll(positions.stream()
                                      .skip(N_ENEMIES - N_SMART_ENEMY)
                                      .map(i -> this.factory.createSmartEnemy(
                                                          this.freeTiles.stream()
                                                                        .filter(p ->
                                                                            !this.getSafeZone().stream()
                                                                                       .filter(q -> q.compareTo(p))
                                                                                       .findFirst().isPresent())
                                                                         .collect(Collectors.toList())
                                                                         .get(i), this))
                                      .collect(Collectors.toSet()));
        this.enemies.addAll(ballomEnemies);
    }

    /**
     * Get the zone where, at the start of the game, the player can start play safely.
     * @return the safe zone
     */
    private Set<Position> getSafeZone() {
        final Set<Position> safeZone = new HashSet<>();
        IntStream.range(START_SAFE_ZONE, END_SAFE_ZONE)
                        .mapToObj(x -> IntStream.range(START_SAFE_ZONE, END_SAFE_ZONE)
                                                .mapToObj(y ->
                                                          new Position(x * SpriteSheet.SPRITE_SIZE_IN_GAME,
                                                                       y * SpriteSheet.SPRITE_SIZE_IN_GAME))
                                                .collect(Collectors.toSet()))
                        .forEach(s -> safeZone.addAll(s));
        return safeZone;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Theme getTheme() {
        return this.theme;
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
    public Set<? extends GameObject> getAllGameObjects() {
        final Set<GameObject> allGameObjects = new HashSet<>();
        allGameObjects.addAll(this.blocks);
        allGameObjects.addAll(this.pickableObjects);
        allGameObjects.addAll(this.enemies);
        allGameObjects.add(this.player);
        allGameObjects.add(this.door);
        if (!this.bombs.isEmpty()) {
          allGameObjects.addAll(this.bombs);
        }
        return Collections.unmodifiableSet(allGameObjects);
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
    public Player getPlayer() {
        return this.player;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Collection<Bomb> getBombs() {
        return Collections.unmodifiableCollection(this.bombs);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Collection<Flame> getFlames() {
        return Collections.unmodifiableCollection(this.flames);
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
    public Optional<PickableObject> getKey() {
        return this.key;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Canvas getCanvas() {
        return this.graphicComponent;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Graph getFreePositionsGraph() {
        final Graph graph = new GraphImpl();
        this.freeTiles.forEach(p -> {
                                        graph.addNode(p);
                                        this.freeTiles.stream()
                                                      .filter(q -> !q.compareTo(p))
                                                      .filter(q -> Double.compare(q.getX() - SpriteSheet.SPRITE_SIZE_IN_GAME,
                                                                                  p.getX()) == 0)
                                                      .forEach(q -> graph.addEdge(p, q, Direction.RIGHT));
                                        this.freeTiles.stream()
                                                       .filter(q -> !q.compareTo(p))
                                                       .filter(q -> Double.compare(q.getX() + SpriteSheet.SPRITE_SIZE_IN_GAME,
                                                                                   p.getX()) == 0)
                                                       .forEach(q -> graph.addEdge(p, q, Direction.LEFT));
                                        this.freeTiles.stream()
                                                       .filter(q -> !q.compareTo(p))
                                                       .filter(q -> Double.compare(q.getY() - SpriteSheet.SPRITE_SIZE_IN_GAME,
                                                                                   p.getY()) == 0)
                                                       .forEach(q -> graph.addEdge(p, q, Direction.DOWN));
                                        this.freeTiles.stream()
                                                       .filter(q -> !q.compareTo(p))
                                                       .filter(q -> Double.compare(q.getY() + SpriteSheet.SPRITE_SIZE_IN_GAME,
                                                                                   p.getY()) == 0)
                                                       .forEach(q -> graph.addEdge(p, q, Direction.UP));
        });
        System.out.println(graph);
        final Iterator<Position> it = this.freeTiles.stream().collect(Collectors.toList()).iterator();
        while (it.hasNext()) {
            final Position p = it.next();
            graph.addNode(p);
            final Iterator<Position> it2 = this.freeTiles.stream().collect(Collectors.toList()).iterator();
            while (it2.hasNext()) {
                if (!it2.next().equals(p)) {
                    final Position q = it.next();
                    if (Double.compare(q.getX() - SpriteSheet.SPRITE_SIZE_IN_GAME, p.getX()) == 0) {
                        graph.addEdge(p, q, Direction.RIGHT);
                    } else if (Double.compare(q.getX() + SpriteSheet.SPRITE_SIZE_IN_GAME, p.getX()) == 0) {
                        graph.addEdge(p, q, Direction.LEFT);
                    } else if (Double.compare(q.getY() - SpriteSheet.SPRITE_SIZE_IN_GAME, p.getY()) == 0) {
                        graph.addEdge(p, q, Direction.DOWN);
                    } else if (Double.compare(q.getY() + SpriteSheet.SPRITE_SIZE_IN_GAME, p.getY()) == 0) {
                        graph.addEdge(p, q, Direction.UP);
                    }
                }
            }
        }
        return graph;
    }

    /**
     * @return the gameContext
     */
    @Override
    public GameContext getGameContext() {
        return this.gameContext;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public <X extends GameObject> void removeObject(final X object) {
        if (this.blocks.contains(object)) {
            this.blocks.remove(object);
            this.freeTiles.add(object.getPosition());
        } else if (this.pickableObjects.contains(object)) {
            this.pickableObjects.remove(object);
            if (this.key.isPresent() && this.key.get().equals(object)) {
                this.key = Optional.empty();
            }
        } else if (this.enemies.contains(object)) {
            this.enemies.remove(object);
        } else if (this.bombs.contains(object)) {
            this.bombs.poll();
        } else if (this.flames.contains(object)) {
            this.flames.remove(object);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void update(final long elapsedTime) {
        this.enemies.forEach(e -> e.update(elapsedTime));
        this.player.update(elapsedTime);
        if (this.bombs != null) {
            this.bombs.forEach(e -> e.update(elapsedTime));
        }
        if (this.flames != null) {
            this.flames.forEach(e -> e.update(elapsedTime));
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void render() {
        this.graphicComponent.render();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean addBomb(final Bomb bomb) {
        return this.bombs.add(bomb);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void addFlames(final Collection<Flame> flames) {
        this.flames.addAll(flames);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void processInput() {
        this.player.processInput();
        this.enemies.forEach(e -> e.processInput());
    }

}
