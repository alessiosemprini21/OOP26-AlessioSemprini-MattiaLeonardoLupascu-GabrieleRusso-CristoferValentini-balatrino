package it.unibo.balatrino.model;

import java.util.List;

/**
 * Contract to recognize the hand type played.
 */
@FunctionalInterface
public interface Evaluation {
    /**
     * Method to recognize the hand type played,
     * does not control if the play is valid, 
     * the controls are already done.
     * 
     * @param cardsPlayed is the list of cards played
     * @return a record with the hand type
     *     and the relevant cards of the hand type
     */
    EvaluationResult evaluate(List<Card> cardsPlayed);
}
