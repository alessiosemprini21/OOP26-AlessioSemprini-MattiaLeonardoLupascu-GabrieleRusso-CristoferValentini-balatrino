package it.unibo.balatrino.model;

import java.util.List;
import java.util.Objects;

/**
 * EvaluationResult is used to store the hand
 * type played by the player and the significant
 * cards played.
 * 
 * @param handType is the hand type played already recognized
 * @param cards is a list with all the relevant cards played
 *     for that certain hand type, there cannot be any identical
 *     cards but there can be cards with the same rank or suit
 */
public record EvaluationResult(HandType handType, List<Card> cards) {

    /**
     * Constructor for the record EvaluationResult,
     *  check that handType is not null and copy cards
     * in an immutable list.
     * 
     * @param handType is the name of the hand type played
     * @param cards are the significant cards played
     */
    public EvaluationResult {
        Objects.requireNonNull(handType);
        cards = List.copyOf(cards);
    }
}
