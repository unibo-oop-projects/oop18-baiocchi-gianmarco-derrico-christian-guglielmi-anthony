package input;

/**
 * This interface models a simply bot that controls the enemy behavior.
 * It extends {@link InputComponent}.
 */
public interface EnemyInputComponent extends InputComponent {

    /**
     * Generates a new enemy command, that has to be added to Commands queue.
     **/
    void generateCommand();

    /**
     * Gets the current difficulty level.
     * @return current difficulty level.
     */
    int getDifficultyLevel();

    /**
     * Increments difficulty level.
     */
    void incrementDifficultyLevel();

}
