package it.unibo.balatrino.model.run;

/**
 * Represents a run and manages its progression through antes and blinds.
 */
public interface Run {

    /**
     * Returns the current ante.
     *
     * @return the current ante
     */
    Ante getCurrentAnte();

    /**
     * Returns the current blind.
     *
     * @return the current blind
     */
    Blind getCurrentBlind();

    /**
     * Advances the blind if the current blind is completed.
     */
    void advanceBlind();

    /**
     * Checks if the run is won.
     *
     * @return true if the game is won, false otherwise
     */
    boolean isWon();

    /**
     * Checks if the run is lost.
     *
     * @return true if the game is lost, false otherwise
     */
    boolean isLost();
}