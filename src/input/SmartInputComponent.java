package input;

import java.util.ArrayList;
import java.util.List;

import model.AbstractEntity;
import physics.Direction;

/**
 * This realizes {@link EnemyInputComponent}.
 * It determines the SmartEnemy's behavior: a path of {@link Direction} is calculated
 * and used in order to guide the SmartEnemy.
 */
public class SmartInputComponent extends AbstractInputComponent implements EnemyInputComponent {

    private static final double PIXEL_ON_SECOND = 2 * 50;
    private int difficultyLevel = 1;

    /**
     * Builds {@code SmartInputComponent}.
     * @param entity : {@link AbstractEntity} that gains the input.
     */
    public SmartInputComponent(final AbstractEntity entity) {
        super(entity);
        this.getEntity().getWorld().getFreePositionsGraph();
        System.out.println(super.getEntity().getWorld().getFreePositionsGraph());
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
        this.difficultyLevel++;
    }

    /**
     * {@inheritDoc}.
     */
    @Override
    public void generateCommand() {
        List<Direction> list = new ArrayList<>();
        list = this.getEntity()
                   .getWorld()
                   .getFreePositionsGraph()
                   .search(this.getEntity().getPosition(), this.getEntity()
                                                               .getWorld()
                                                               .getPlayer()
                                                               .getPosition());
        System.out.println(super.getEntity().getPosition());
        System.out.println(list);
        if (!list.isEmpty()) {
            super.createCommand(list.remove(0), PIXEL_ON_SECOND * this.difficultyLevel);
        } else {
            super.createCommand(Direction.STOP, 0);
        }
    }

}
