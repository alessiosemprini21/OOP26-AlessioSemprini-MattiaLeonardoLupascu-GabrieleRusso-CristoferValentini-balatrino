package it.unibo.balatrino.model.run;

/**
 * Represents a blind with its score, hands and discards.
 */
public interface Blind {

    /**
     * Returns the number that represents the blind.
     *
     * @return the number that represents the blind
     */
    int getNumber();

    /**
     * Returns the target score.
     *
     * @return the target score
     */
    int getTargetScore();

    /**
     * Returns the current score.
     *
     * @return the current score
     */
    int getCurrentScore();

    /**
     * Returns the remaining hands to play.
     *
     * @return the remaining hands
     */
    int getRemainingHands();

    /**
     * Returns the remaining discards to use.
     *
     * @return the remaining discards
     */
    int getRemainingDiscards();

    /**
     * Adds the points to the score.
     *
     * @param points to add to the score
     */
    void addScore(int points);

    /**
     * Reduces the remaining hand by one.
     */
    void useHand();

    /**
     * Reduces the remaining discards by one.
     */
    void useDiscard();

    /**
     * Checks if the target is reached.
     *
     * @return true if it is reached, false otherwise
     */
    boolean isTargetReached();

    /**
     * Checks if the blind has any hands left.
     *
     * @return true if it does, false otherwise
     */
    boolean hasHandsLeft();

    /**
     * Checks if the blind has any discards left.
     *
     * @return true if it does, false otherwise
     */
    boolean hasDiscardsLeft();
}