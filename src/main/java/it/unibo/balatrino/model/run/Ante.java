package it.unibo.balatrino.model.run;

/**
 * Represents an ante and manages the progression through blinds.
 */
public interface Ante {

    /**
     * Returns the number that identifies the ante.
     *
     * @return the identifier of the ante
     */
    int getNumber();

    /**
     * Returns the current blind.
     *
     * @return the current blind
     */
    Blind getCurrentBlind();

    /**
     * Advances the blind if the current one is completed.
     */
    void advanceBlind();

    /**
     * Checks if the ante is completed.
     *
     * @return true if the ante is completed, false otherwise
     */
    boolean isCompleted();
}