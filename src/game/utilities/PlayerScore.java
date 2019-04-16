/**
 * 
 */
package game.utilities;

import java.io.Serializable;

/**
 * An interface to managed the player score.
 */
public interface PlayerScore extends Serializable {

    /**
     * A getter to the actual score.
     * 
     * @return getter the score.
     */
    int getScore();

    /**
     * A adder to increase or decrease the score. 
     * 
     * @param score the score to be added.
     */
    void addScore(int score);
}
