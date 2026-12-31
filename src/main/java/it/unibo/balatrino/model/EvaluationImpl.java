package it.unibo.balatrino.model;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Implementation of functional interface Evaluation.
 */
final class EvaluationImpl implements Evaluation {

    private static final int STRAIGHT_FLUSH_MIN = 5;
    private static final int FOUR_OF_A_KIND_MIN = 4;
    private static final int FULL_HOUSE_MIN = 5;
    private static final int FLUSH_MIN = 5;
    private static final int STRAIGHT_MIN = 5;
    private static final int THREE_OF_A_KIND_MIN = 3;
    private static final int TWO_PAIR_MIN = 4;
    private static final int PAIR_MIN = 2;

    /**
     * Method to count how many times each rank
     * of the cards played appear.
     * 
     * @param cardsPlayed are the cards played
     * @return a map with the rank and how many
     *     it appears
     */
    private Map<Rank, Integer> countRanks(final List<Card> cardsPlayed) {
        final Map<Rank, Integer> countRanks = new EnumMap<>(Rank.class);
        for (final Card card : cardsPlayed) {
            countRanks.merge(card.getRank(), 1, (existing, newValue) -> existing + newValue);
        }
        return countRanks;
    }

    /**
     * Method that checks if the hand type played
     * is high card.
     * 
     * @param cardsPlayed are the cards played
     * @return a record with the hand type
     *     and the high card
     */
    private EvaluationResult highCard(final List<Card> cardsPlayed) {
        Card highCard = cardsPlayed.getFirst();
        for (final Card card : cardsPlayed) {
            if (card.getRank().getStrength() > highCard.getRank().getStrength()) {
                highCard = card;
            }
        }
        return new EvaluationResult(HandType.HIGH_CARD, List.of(highCard));
    }

    /**
     * Method that checks if the hand type played
     * is pair.
     * 
     * @param cardsPlayed are the cards played
     * @param countRanks is a map that contains the Rank
     *     and how many times it appears in the cards played
     * @return Optional empty if the hand played is not pair
     *     or a record EvaluationResult if the hand type is pair
     */
    private Optional<EvaluationResult> pair(final List<Card> cardsPlayed, final Map<Rank, Integer> countRanks) {
        if (cardsPlayed.size() >= PAIR_MIN) {
            return Optional.empty();
        }
        for (final var entry : countRanks.entrySet()) {
            if (entry.getValue() == PAIR_MIN) {
                final List<Card> pairCards = new ArrayList<>();
                for (final Card card : cardsPlayed) {
                    if (card.getRank() == entry.getKey()) {
                        pairCards.add(card);
                    }
                }
                return Optional.of(new EvaluationResult(HandType.PAIR, pairCards));
            }
        }
        return Optional.empty();
    }

    @Override
    public EvaluationResult evaluate(final List<Card> cardsPlayed) {
        final Map<Rank, Integer> countRanks = countRanks(cardsPlayed);
        final Optional<EvaluationResult> result;
        result = pair(cardsPlayed, countRanks);
        if (result.isPresent()) {
            return result.get();
        }
        return highCard(cardsPlayed);
    }
}
