package input;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

import model.BalloomEnemy;
import physics.Direction;

/**
 * This class implements BalloomEnemy InputComponent.
 * It generates a new random move to be performed by A BalloomEnemy,
 * every three second passed by last move.
 */
public class IaBalloomComponent implements InputComponent, EnemyInputComponent {

    private final BalloomEnemy balloom;
    private final Random randomizer;
    private final int directionsNumber;
    private final List<Direction> directions;
    private int difficultyLvl = 1;
    //private static final double PIXEL_TO_SECONDS = (SpriteSheet.SPRITE_IN_GAME * difficultyLvl);
    private static final double PIXEL_TO_SECONDS = 50; //Tile walked in a second.

    /**
     * Creates IaBalloomComponent.
     * @param en : BalloomEnemy new command is referred to.
     */
    public IaBalloomComponent(final BalloomEnemy en) {
        this.balloom = en;
        this.randomizer = new Random();
        this.directions = Arrays.asList(Direction.UP, Direction.DOWN, Direction.LEFT, Direction.RIGHT);
        this.directionsNumber = this.directions.size();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void generateCommand() {
        final int dirIndex = this.randomizer.nextInt(this.directionsNumber);
        final Direction nextDirection = this.directions.get(dirIndex);
        switch (nextDirection) {
        case UP:
            this.addCommand(() -> {
                this.balloom.setSpaceX(0);
                this.balloom.setSpaceY(-PIXEL_TO_SECONDS);
            });
        case DOWN:
            this.addCommand(() -> {
                this.balloom.setSpaceX(0);
                this.balloom.setSpaceY(+PIXEL_TO_SECONDS);
            });
        case LEFT:
            this.addCommand(() -> {
                this.balloom.setSpaceX(-PIXEL_TO_SECONDS);
                this.balloom.setSpaceY(0);
            });
        case RIGHT:
            this.addCommand(() -> {
                this.balloom.setSpaceX(+PIXEL_TO_SECONDS);
                this.balloom.setSpaceY(0);
            });
        default:
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void addCommand(final Command newCommand) {
       this.balloom.getCommandQueue().add(newCommand);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int getDifficultyLevel() {
        return this.difficultyLvl;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void incrementDifficultyLevel() {
        this.difficultyLvl++;
    }

}
