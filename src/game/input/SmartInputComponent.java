package game.input;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import game.graphics.SpriteSheet;
import game.input.graph.Graph;
import game.input.graph.GraphImpl;
import game.objects.entities.DynamicObject;
import game.physics.Direction;
import game.utilities.Pair;
import game.utilities.Position;

/**
 * This class models a {@link EnemyInputComponent}.
 * It determines the SmartEnemy's behavior: a path of {@link Direction} is calculated
 * and used in order to guide the SmartEnemy to the player.
 */
public class SmartInputComponent extends AbstractInputComponent implements EnemyInputComponent {

    private final double pixelOnSecond;

    private int difficultyLevel = 1;
    private int tileNumber;
    private Graph graph;

    /**
     * Builds {@code SmartInputComponent}.
     *
     * @param entity {@link DynamicObject}.
     * @param distance covered by the enemy in a second.
     */
    public SmartInputComponent(final DynamicObject entity, final double distance) {
        super(entity);
        this.pixelOnSecond = distance;
    }

    /**
     * {@inheritDoc}.
     */
    @Override
    public int getDifficultyLevel() {
        return this.difficultyLevel;
    }

    /**
     * {@inheritDoc}.
     */
    @Override
    public void incrementDifficultyLevel() {
        this.difficultyLevel += 1;
    }

    /**
     * {@inheritDoc}.
     */
    @Override
    public void generateCommand() {
        List<Direction> list = new ArrayList<>();
        final int tileNumber = this.getEntity().getWorld().getFreePosition().size();
        if (this.tileNumber < tileNumber) {
            this.tileNumber = tileNumber;
            this.createGraph();
        }
        list = this.graph
                   .search(this.getEntity().getPosition(), this.getEntity()
                                                               .getWorld()
                                                               .getPlayer()
                                                               .getPosition());
        if (!list.isEmpty()) {
            super.createDirectionCommand(list.remove(0), (this.pixelOnSecond * SpriteSheet.SPRITE_SIZE_IN_GAME) * this.difficultyLevel);
        } else {
            super.createDirectionCommand(Direction.STOP, 0);
        }
    }

    private void createGraph() {
        this.graph = new GraphImpl();
        final Set<Position> freePos = this.getEntity().getWorld().getFreePosition();
        freePos.forEach(p -> {
            final Position pos = new Position(p);
            if (!this.graph.containsNode(pos)) {
                this.graph.addNode(pos);
            }
            this.addEdges(pos, freePos);
        });
    }

    private void addEdges(final Position position, final Set<Position> freePos) {
        final Set<Pair<Position, Direction>> adiax = new HashSet<>(Arrays.asList(
                new Pair<>(new Position(position.getX() + SpriteSheet.SPRITE_SIZE_IN_GAME, position.getY()),
                        Direction.RIGHT),
                new Pair<>(new Position(position.getX() - SpriteSheet.SPRITE_SIZE_IN_GAME, position.getY()),
                        Direction.LEFT),
                new Pair<>(new Position(position.getX(), position.getY() + SpriteSheet.SPRITE_SIZE_IN_GAME),
                        Direction.DOWN),
                new Pair<>(new Position(position.getX(), position.getY() - SpriteSheet.SPRITE_SIZE_IN_GAME),
                        Direction.UP)));
        adiax.stream().filter(
                t -> freePos.stream()
                                   .anyMatch(p -> p.equals(t.getFirst())))
                .forEach(n -> {
                    if (!graph.containsNode(n.getFirst())) {
                        graph.addNode(n.getFirst());
                    }
                    graph.addEdge(position, n.getFirst(), n.getSecond());
                });
    }

}
