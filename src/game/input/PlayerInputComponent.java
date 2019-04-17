package game.input;

import game.physics.Direction;
import game.utilities.Position;

/**
 * Interface to models the player input and manage its commands in the game.
 */
public interface PlayerInputComponent extends InputComponent {

    /**
     * It moves the player in a specific {@link Direction}.
     *
     * @param way to take in the next movement
     */
    void move(Direction way);

    /**
     * It stops player's movement.
     */
    void stop();

    /**
     * It drops the bomb in a specific {@link Position}.
     *
     * @param position where to drop the bomb
     */
    void dropBomb(Position position);
}
