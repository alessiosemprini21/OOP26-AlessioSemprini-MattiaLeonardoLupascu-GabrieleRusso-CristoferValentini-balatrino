package it.unibo.balatrino.model;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * Implementation of functional interface Evaluation.
 */
final class EvaluationImpl implements Evaluation {

    private static final Set<Rank> ACE_LOW_STRAIGHT = Set.of(Rank.ACE, Rank.TWO,
                                Rank.THREE, Rank.FOUR, Rank.FIVE);
    private static final int STRAIGHT_MIN = 5;
    private static final int FLUSH_MIN = 5;
    private static final int FOUR_OF_A_KIND_MIN = 4;
    private static final int FULL_HOUSE_MIN = 5;
    private static final int TWO_PAIR_MIN = 4;
    private static final int THREE_OF_A_KIND_MIN = 3;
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
     * Method to count the cards played of 
     * a given rank.
     * 
     * @param cardsPlayed is the list of cards played
     * @param rank is the given rank
     * @return a list with only the cards playeds of
     *     the given rank
     */
    private List<Card> cardsOfRank(final List<Card> cardsPlayed, final Rank rank) {
        final List<Card> cardsOfRank = new ArrayList<>();
        for (final Card card : cardsPlayed) {
            if (card.getRank() == rank) {
                cardsOfRank.add(card);
            }
        }
        return cardsOfRank;
    }

    /**
     * Method that checks if all the cards played
     * have the same suit.
     * 
     * @param cardsPlayed are the cards played
     * @return true if all the cards played have the same suit
     *     or false if they don't have the same suit
     */
    private boolean sameSuit(final List<Card> cardsPlayed) {
        final Suit cardSuit = cardsPlayed.getFirst().getSuit();
        for (final Card card : cardsPlayed) {
            if (cardSuit != card.getSuit()) {
                return false;
            }
        }
        return true;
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
     * @param countRanks is a map that contains the Ranks
     *     and how many times it appears in the cards played
     * @return Optional empty if the hand played is not pair
     *     or a record EvaluationResult if the hand type is pair
     */
    private Optional<EvaluationResult> pair(final List<Card> cardsPlayed, final Map<Rank, Integer> countRanks) {
        if (cardsPlayed.size() < PAIR_MIN) {
            return Optional.empty();
        }
        for (final var entry : countRanks.entrySet()) {
            if (entry.getValue() == PAIR_MIN) {
                final List<Card> pairCards = cardsOfRank(cardsPlayed, entry.getKey());
                return Optional.of(new EvaluationResult(HandType.PAIR, pairCards));
            }
        }
        return Optional.empty();
    }

    /**
     * Method that checks if the hand type played
     * is three of a kind.
     * 
     * @param cardsPlayed are the cards played
     * @param countRanks is a map that contains the Ranks
     *     and how many times it appears in the cards played
     * @return Optional empty if the hand played is not three of
     *     a kind or a record EvaluationResult if the hand type
     *     is three of a kind
     */
    private Optional<EvaluationResult> threeOfAKind(final List<Card> cardsPlayed, final Map<Rank, Integer> countRanks) {
        if (cardsPlayed.size() < THREE_OF_A_KIND_MIN) {
            return Optional.empty();
        }
        for (final var entry : countRanks.entrySet()) {
            if (entry.getValue() == THREE_OF_A_KIND_MIN) {
                final List<Card> threeOfAKindCards = cardsOfRank(cardsPlayed, entry.getKey());
                return Optional.of(new EvaluationResult(HandType.THREE_OF_A_KIND, threeOfAKindCards));
            }
        }
        return Optional.empty();
    }

    /**
     * Method that checks if the hand type played
     * is two pair.
     * 
     * @param cardsPlayed are the cards played
     * @param countRanks is a map that contains the Ranks
     *     and how many times it appears in the cards played
     * @return Optional empty if the hand played is not two pair
     *     or a record EvaluationResult if the hand type
     *     is two pair
     */
    private Optional<EvaluationResult> twoPair(final List<Card> cardsPlayed, final Map<Rank, Integer> countRanks) {
        if (cardsPlayed.size() < TWO_PAIR_MIN) {
            return Optional.empty();
        }
        final List<Rank> pairsRank = new ArrayList<>();
        for (final var entry : countRanks.entrySet()) {
            if (entry.getValue() == PAIR_MIN) {
                pairsRank.add(entry.getKey());
                if (pairsRank.size() == 2) {
                    final List<Card> twoPairCards = new ArrayList<>();
                    twoPairCards.addAll(cardsOfRank(cardsPlayed, pairsRank.get(0)));
                    twoPairCards.addAll(cardsOfRank(cardsPlayed, pairsRank.get(1)));
                    return Optional.of(new EvaluationResult(HandType.TWO_PAIR, twoPairCards));
                }
            }
        }
        return Optional.empty();
    }

    /**
     * Method that checks if the hand type played
     * is full house.
     * 
     * @param cardsPlayed are the cards played
     * @param countRanks is a map that contains the Ranks
     *     and how many times it appears in the cards played
     * @return Optional empty if the hand played is not full house
     *     or a record EvaluationResult if the hand type
     *     is full house
     */
    private Optional<EvaluationResult> fullHouse(final List<Card> cardsPlayed, final Map<Rank, Integer> countRanks) {
        if (cardsPlayed.size() < FULL_HOUSE_MIN) {
            return Optional.empty();
        }
        final List<Card> fullHouseCards = new ArrayList<>();
        for (final var entry : countRanks.entrySet()) {
            if (entry.getValue() == THREE_OF_A_KIND_MIN) {
                final List<Card> threeOfAKindCards = cardsOfRank(cardsPlayed, entry.getKey());
                fullHouseCards.addAll(threeOfAKindCards);
            }
            if (entry.getValue() == PAIR_MIN) {
                final List<Card> pairCards = cardsOfRank(cardsPlayed, entry.getKey());
                fullHouseCards.addAll(pairCards);
            }
            if (fullHouseCards.size() == FULL_HOUSE_MIN) {
                return Optional.of(new EvaluationResult(HandType.FULL_HOUSE, fullHouseCards));
            }
        }
        return Optional.empty();
    }

    /**
     * Method that checks if the hand type played
     * is four of a kind.
     * 
     * @param cardsPlayed are the cards played
     * @param countRanks is a map that contains the Ranks
     *     and how many times it appears in the cards played
     * @return Optional empty if the hand played is not four of a kind
     *     or a record EvaluationResult if the hand type
     *     is four of a kind
     */
    private Optional<EvaluationResult> fourOfAKind(final List<Card> cardsPlayed, final Map<Rank, Integer> countRanks) {
        if (cardsPlayed.size() < FOUR_OF_A_KIND_MIN) {
            return Optional.empty();
        }
        for (final var entry : countRanks.entrySet()) {
            if (entry.getValue() == FOUR_OF_A_KIND_MIN) {
                final List<Card> fourOfAKindCards = cardsOfRank(cardsPlayed, entry.getKey());
                return Optional.of(new EvaluationResult(HandType.FOUR_OF_A_KIND, fourOfAKindCards));
            }
        }
        return Optional.empty();
    }

    /**
     * Method that checks if the hand type played
     * is flush.
     * 
     * @param cardsPlayed are the cards played
     * @return Optional empty if the hand played is not flush
     *     or a record EvaluationResult if the hand type
     *     is flush
     */
    private Optional<EvaluationResult> flush(final List<Card> cardsPlayed) {
        if (cardsPlayed.size() < FLUSH_MIN) {
            return Optional.empty();
        }
        if (sameSuit(cardsPlayed)) {
            return Optional.of(new EvaluationResult(HandType.FLUSH, cardsPlayed));
        }
        return Optional.empty();
    }

    /**
     * Method that checks if the hand type played
     * is straight.
     * 
     * @param cardsPlayed are the cards played
     * @param countRanks is a map that contains the Ranks
     *     and how many times it appears in the cards played
     * @return Optional empty if the hand played is not straight
     *     or a record EvaluationResult if the hand type
     *     is straight
     */
    private Optional<EvaluationResult> straight(final List<Card> cardsPlayed, final Map<Rank, Integer> countRanks) {
        if (cardsPlayed.size() < STRAIGHT_MIN || countRanks.size() != STRAIGHT_MIN) {
            return Optional.empty();
        }
        if (countRanks.keySet().equals(ACE_LOW_STRAIGHT)) {
            return Optional.of(new EvaluationResult(HandType.STRAIGHT, cardsPlayed));
        }
        Card highCard = cardsPlayed.getFirst();
        Card lowCard = cardsPlayed.getFirst();
        for (final Card card : cardsPlayed) {
            if (card.getRank().getStrength() > highCard.getRank().getStrength()) {
                highCard = card;
            }
            if (card.getRank().getStrength() < lowCard.getRank().getStrength()) {
                lowCard = card;
            }
        }
        if (highCard.getRank().getStrength() - lowCard.getRank().getStrength() == 4) {
            return Optional.of(new EvaluationResult(HandType.STRAIGHT, cardsPlayed));
        }
        return Optional.empty();
    }

    /**
     * Method that checks if the hand type played
     * is straight flush.
     * 
     * @param cardsPlayed are the cards played
     * @param countRanks is a map that contains the Ranks
     *     and how many times it appears in the cards played
     * @return Optional empty if the hand played is not straight flush
     *     or a record EvaluationResult if the hand type
     *     is straight flush
     */
    private Optional<EvaluationResult> straightFlush(final List<Card> cardsPlayed, final Map<Rank, Integer> countRanks) {
        if (sameSuit(cardsPlayed) && straight(cardsPlayed, countRanks).isPresent()) {
            return Optional.of(new EvaluationResult(HandType.STRAIGHT_FLUSH, cardsPlayed));
        }
        return Optional.empty();
    }

    @Override
    public EvaluationResult evaluate(final List<Card> cardsPlayed) {
        final Map<Rank, Integer> countRanks = countRanks(cardsPlayed);
        Optional<EvaluationResult> result;
        result = straightFlush(cardsPlayed, countRanks);
        if (result.isPresent()) {
            return result.get();
        }
        result = fourOfAKind(cardsPlayed, countRanks);
        if (result.isPresent()) {
            return result.get();
        }
        result = fullHouse(cardsPlayed, countRanks);
        if (result.isPresent()) {
            return result.get();
        }
        result = flush(cardsPlayed);
        if (result.isPresent()) {
            return result.get();
        }
        result = straight(cardsPlayed, countRanks);
        if (result.isPresent()) {
            return result.get();
        }
        result = threeOfAKind(cardsPlayed, countRanks);
        if (result.isPresent()) {
            return result.get();
        }
        result = twoPair(cardsPlayed, countRanks);
        if (result.isPresent()) {
            return result.get();
        }
        result = pair(cardsPlayed, countRanks);
        if (result.isPresent()) {
            return result.get();
        }
        return highCard(cardsPlayed);
    }
}
