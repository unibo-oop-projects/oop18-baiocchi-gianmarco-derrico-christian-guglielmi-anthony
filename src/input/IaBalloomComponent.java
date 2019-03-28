package input;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import graphics.SpriteSheet;
import model.BalloomEnemy;
import physics.Direction;

/**
 * This class implements BalloomEnemy InputComponent.
 * It generates a new random move to be performed by A BalloomEnemy,
 * every three second passed by last move.
 */
public class IaBalloomComponent implements InputComponent, EnemyInputComponent {

    private static final int TILES_PER_SECONDS = 3;
    private final BalloomEnemy balloom;
    private final Random randomizer;
    private final int directionsNumber;
    private final List<Direction> directions;
    private int difficultyLvl = 1;
    private final double pixelToSeconds;

    /**
     * Creates IaBalloomComponent.
     * @param en : BalloomEnemy new command is referred to.
     */
    public IaBalloomComponent(final BalloomEnemy en) {
        this.balloom = en;
        this.randomizer = new Random();
        this.directions = new ArrayList<Direction>(Arrays.asList(Direction.UP, Direction.DOWN, Direction.LEFT, Direction.RIGHT));
        this.directionsNumber = this.directions.size();
        this.pixelToSeconds = (TILES_PER_SECONDS * SpriteSheet.SPRITE_SIZE_IN_GAME) * difficultyLvl;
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
                this.balloom.setSpaceY(-pixelToSeconds);
            });
        case DOWN:
            this.addCommand(() -> {
                this.balloom.setSpaceX(0);
                this.balloom.setSpaceY(+pixelToSeconds);
            });
        case LEFT:
            this.addCommand(() -> {
                this.balloom.setSpaceX(-pixelToSeconds);
                this.balloom.setSpaceY(0);
            });
        case RIGHT:
            this.addCommand(() -> {
                this.balloom.setSpaceX(+pixelToSeconds);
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
        this.difficultyLvl += 1;
    }

}
