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

    public EvaluationResult {
        Objects.requireNonNull(handType);
        cards = List.copyOf(cards);
    }
}
