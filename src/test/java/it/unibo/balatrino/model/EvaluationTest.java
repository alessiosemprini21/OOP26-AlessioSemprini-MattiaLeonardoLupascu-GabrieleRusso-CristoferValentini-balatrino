package it.unibo.balatrino.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;

/**
 * Simple test for {@link it.unibo.balatrino.model.EvaluationImpl}.
 */

final class EvaluationTest {

    private final Evaluation play = new EvaluationImpl();

    @Test
    void testOneHighCard() {
        final List<Card> cards = new ArrayList<>();
        cards.add(new Card(Rank.ACE, Suit.DIAMONDS));
        final EvaluationResult result = play.evaluate(cards);
        assertEquals(HandType.HIGH_CARD, result.handType());
        assertEquals(cards, result.cards());
    }

    @Test
    void testDifferentRanks() {
        final List<Card> cards = new ArrayList<>();
        cards.add(new Card(Rank.TWO, Suit.CLUBS));
        cards.add(new Card(Rank.FOUR, Suit.HEARTS));
        cards.add(new Card(Rank.SIX, Suit.SPADES));
        cards.add(new Card(Rank.EIGHT, Suit.SPADES));
        cards.add(new Card(Rank.JACK, Suit.DIAMONDS));
        final EvaluationResult result = play.evaluate(cards);
        assertEquals(HandType.HIGH_CARD, result.handType());
        assertEquals(1, result.cards().size());
        assertEquals(new Card(Rank.JACK, Suit.DIAMONDS), result.cards().getFirst());
    }

    @Test
    void testDifferentRanksWithAce() {
        final List<Card> cards = new ArrayList<>();
        cards.add(new Card(Rank.TWO, Suit.CLUBS));
        cards.add(new Card(Rank.FOUR, Suit.HEARTS));
        cards.add(new Card(Rank.ACE, Suit.SPADES));
        cards.add(new Card(Rank.EIGHT, Suit.SPADES));
        cards.add(new Card(Rank.JACK, Suit.DIAMONDS));
        final EvaluationResult result = play.evaluate(cards);
        assertEquals(HandType.HIGH_CARD, result.handType());
        assertEquals(1, result.cards().size());
        assertEquals(new Card(Rank.ACE, Suit.SPADES), result.cards().getFirst());
    }

    @Test
    void testOnePair() {
        final List<Card> cards = new ArrayList<>();
        cards.add(new Card(Rank.THREE, Suit.DIAMONDS));
        cards.add(new Card(Rank.THREE, Suit.CLUBS));
        final EvaluationResult result = play.evaluate(cards);
        assertEquals(HandType.PAIR, result.handType());
        assertEquals(cards, result.cards());
    }

    @Test
    void testOnePairWithMoreCards() {
        final List<Card> cards = new ArrayList<>();
        cards.add(new Card(Rank.TWO, Suit.CLUBS));
        cards.add(new Card(Rank.TWO, Suit.HEARTS));
        cards.add(new Card(Rank.ACE, Suit.SPADES));
        cards.add(new Card(Rank.EIGHT, Suit.SPADES));
        cards.add(new Card(Rank.JACK, Suit.DIAMONDS));
        final EvaluationResult result = play.evaluate(cards);
        assertEquals(HandType.PAIR, result.handType());
        assertEquals(2, result.cards().size());
        assertEquals(List.of(new Card(Rank.TWO, Suit.CLUBS), new Card(Rank.TWO, Suit.HEARTS)), result.cards());
    }

    @Test
    void testPairWithThreeCards() {
        final List<Card> cards = new ArrayList<>();
        cards.add(new Card(Rank.TWO, Suit.CLUBS));
        cards.add(new Card(Rank.TWO, Suit.HEARTS));
        cards.add(new Card(Rank.ACE, Suit.SPADES));
        final EvaluationResult result = play.evaluate(cards);
        assertEquals(HandType.PAIR, result.handType());
        assertEquals(2, result.cards().size());
        assertEquals(List.of(new Card(Rank.TWO, Suit.CLUBS), new Card(Rank.TWO, Suit.HEARTS)), result.cards());
    }

    @Test
    void testThreeOfAKindWithThreeCards() {
        final List<Card> cards = new ArrayList<>();
        cards.add(new Card(Rank.TWO, Suit.CLUBS));
        cards.add(new Card(Rank.TWO, Suit.HEARTS));
        cards.add(new Card(Rank.TWO, Suit.SPADES));
        final EvaluationResult result = play.evaluate(cards);
        assertEquals(HandType.THREE_OF_A_KIND, result.handType());
        assertEquals(3, result.cards().size());
        assertEquals(List.of(new Card(Rank.TWO, Suit.CLUBS), new Card(Rank.TWO, Suit.HEARTS), 
                        new Card(Rank.TWO, Suit.SPADES)), result.cards());
    }

    @Test
    void testThreeOfAKindWithFullHand() {
        final List<Card> cards = new ArrayList<>();
        cards.add(new Card(Rank.FIVE, Suit.CLUBS));
        cards.add(new Card(Rank.FIVE, Suit.HEARTS));
        cards.add(new Card(Rank.FIVE, Suit.SPADES));
        cards.add(new Card(Rank.ACE, Suit.SPADES));
        cards.add(new Card(Rank.SEVEN, Suit.SPADES));
        final EvaluationResult result = play.evaluate(cards);
        assertEquals(HandType.THREE_OF_A_KIND, result.handType());
        assertEquals(3, result.cards().size());
        assertEquals(List.of(new Card(Rank.FIVE, Suit.CLUBS), new Card(Rank.FIVE, Suit.HEARTS), 
                        new Card(Rank.FIVE, Suit.SPADES)), result.cards());
    }

    @Test
    void testTwoPairWithFourCards() {
        final List<Card> cards = new ArrayList<>();
        cards.add(new Card(Rank.FIVE, Suit.CLUBS));
        cards.add(new Card(Rank.FIVE, Suit.HEARTS));
        cards.add(new Card(Rank.ACE, Suit.SPADES));
        cards.add(new Card(Rank.ACE, Suit.CLUBS));
        final EvaluationResult result = play.evaluate(cards);
        assertEquals(HandType.TWO_PAIR, result.handType());
        assertEquals(4, result.cards().size());
        assertEquals(Set.copyOf(List.of(new Card(Rank.FIVE, Suit.CLUBS), new Card(Rank.FIVE, Suit.HEARTS), 
                        new Card(Rank.ACE, Suit.SPADES), new Card(Rank.ACE, Suit.CLUBS))), Set.copyOf(result.cards()));
    }

    @Test
    void testTwoPairWithFullHand() {
        final List<Card> cards = new ArrayList<>();
        cards.add(new Card(Rank.FIVE, Suit.CLUBS));
        cards.add(new Card(Rank.FIVE, Suit.HEARTS));
        cards.add(new Card(Rank.ACE, Suit.SPADES));
        cards.add(new Card(Rank.ACE, Suit.CLUBS));
        cards.add(new Card(Rank.TWO, Suit.CLUBS));
        final EvaluationResult result = play.evaluate(cards);
        assertEquals(HandType.TWO_PAIR, result.handType());
        assertEquals(4, result.cards().size());
        assertEquals(Set.copyOf(List.of(new Card(Rank.FIVE, Suit.CLUBS), new Card(Rank.FIVE, Suit.HEARTS), 
                        new Card(Rank.ACE, Suit.SPADES), new Card(Rank.ACE, Suit.CLUBS))), Set.copyOf(result.cards()));
    }

    @Test
    void testFullHouse() {
        final List<Card> cards = new ArrayList<>();
        final int expectedSize = 5;
        cards.add(new Card(Rank.FIVE, Suit.CLUBS));
        cards.add(new Card(Rank.FIVE, Suit.HEARTS));
        cards.add(new Card(Rank.ACE, Suit.SPADES));
        cards.add(new Card(Rank.ACE, Suit.CLUBS));
        cards.add(new Card(Rank.ACE, Suit.DIAMONDS));
        final EvaluationResult result = play.evaluate(cards);
        assertEquals(HandType.FULL_HOUSE, result.handType());
        assertEquals(expectedSize, result.cards().size());
        assertEquals(Set.copyOf(List.of(new Card(Rank.FIVE, Suit.CLUBS), new Card(Rank.FIVE, Suit.HEARTS), 
                        new Card(Rank.ACE, Suit.SPADES), new Card(Rank.ACE, Suit.CLUBS),
                        new Card(Rank.ACE, Suit.DIAMONDS))), Set.copyOf(result.cards()));
    }

    @Test
    void testFourOfAKind() {
        final List<Card> cards = new ArrayList<>();
        final int expectedSize = 4;
        cards.add(new Card(Rank.FIVE, Suit.CLUBS));
        cards.add(new Card(Rank.ACE, Suit.HEARTS));
        cards.add(new Card(Rank.ACE, Suit.SPADES));
        cards.add(new Card(Rank.ACE, Suit.CLUBS));
        cards.add(new Card(Rank.ACE, Suit.DIAMONDS));
        final EvaluationResult result = play.evaluate(cards);
        assertEquals(HandType.FOUR_OF_A_KIND, result.handType());
        assertEquals(expectedSize, result.cards().size());
        assertEquals(Set.copyOf(List.of(new Card(Rank.ACE, Suit.HEARTS), 
                        new Card(Rank.ACE, Suit.SPADES), new Card(Rank.ACE, Suit.CLUBS),
                        new Card(Rank.ACE, Suit.DIAMONDS))), Set.copyOf(result.cards()));
    }

    @Test
    void testFlush() {
        final List<Card> cards = new ArrayList<>();
        final int expectedSize = 5;
        cards.add(new Card(Rank.FIVE, Suit.CLUBS));
        cards.add(new Card(Rank.FOUR, Suit.CLUBS));
        cards.add(new Card(Rank.THREE, Suit.CLUBS));
        cards.add(new Card(Rank.SEVEN, Suit.CLUBS));
        cards.add(new Card(Rank.ACE, Suit.CLUBS));
        final EvaluationResult result = play.evaluate(cards);
        assertEquals(HandType.FLUSH, result.handType());
        assertEquals(expectedSize, result.cards().size());
        assertEquals(Set.copyOf(List.of(new Card(Rank.FIVE, Suit.CLUBS), new Card(Rank.FOUR, Suit.CLUBS), 
                        new Card(Rank.THREE, Suit.CLUBS), new Card(Rank.SEVEN, Suit.CLUBS),
                        new Card(Rank.ACE, Suit.CLUBS))), Set.copyOf(result.cards()));
    }

    @Test
    void testStraight() {
        final List<Card> cards = new ArrayList<>();
        final int expectedSize = 5;
        cards.add(new Card(Rank.TWO, Suit.CLUBS));
        cards.add(new Card(Rank.THREE, Suit.CLUBS));
        cards.add(new Card(Rank.FOUR, Suit.CLUBS));
        cards.add(new Card(Rank.FIVE, Suit.DIAMONDS));
        cards.add(new Card(Rank.SIX, Suit.HEARTS));
        final EvaluationResult result = play.evaluate(cards);
        assertEquals(HandType.STRAIGHT, result.handType());
        assertEquals(expectedSize, result.cards().size());
        assertEquals(Set.copyOf(List.of(new Card(Rank.TWO, Suit.CLUBS), new Card(Rank.THREE, Suit.CLUBS), 
                        new Card(Rank.FOUR, Suit.CLUBS), new Card(Rank.FIVE, Suit.DIAMONDS),
                        new Card(Rank.SIX, Suit.HEARTS))), Set.copyOf(result.cards()));
    }

    @Test
    void testStraightLowAce() {
        final List<Card> cards = new ArrayList<>();
        final int expectedSize = 5;
        cards.add(new Card(Rank.TWO, Suit.CLUBS));
        cards.add(new Card(Rank.THREE, Suit.CLUBS));
        cards.add(new Card(Rank.FOUR, Suit.CLUBS));
        cards.add(new Card(Rank.FIVE, Suit.DIAMONDS));
        cards.add(new Card(Rank.ACE, Suit.HEARTS));
        final EvaluationResult result = play.evaluate(cards);
        assertEquals(HandType.STRAIGHT, result.handType());
        assertEquals(expectedSize, result.cards().size());
        assertEquals(Set.copyOf(List.of(new Card(Rank.TWO, Suit.CLUBS), new Card(Rank.THREE, Suit.CLUBS), 
                        new Card(Rank.FOUR, Suit.CLUBS), new Card(Rank.FIVE, Suit.DIAMONDS),
                        new Card(Rank.ACE, Suit.HEARTS))), Set.copyOf(result.cards()));
    }

    @Test
    void testStraightHighAce() {
        final List<Card> cards = new ArrayList<>();
        final int expectedSize = 5;
        cards.add(new Card(Rank.ACE, Suit.CLUBS));
        cards.add(new Card(Rank.KING, Suit.CLUBS));
        cards.add(new Card(Rank.QUEEN, Suit.CLUBS));
        cards.add(new Card(Rank.JACK, Suit.DIAMONDS));
        cards.add(new Card(Rank.TEN, Suit.HEARTS));
        final EvaluationResult result = play.evaluate(cards);
        assertEquals(HandType.STRAIGHT, result.handType());
        assertEquals(expectedSize, result.cards().size());
        assertEquals(Set.copyOf(List.of(new Card(Rank.ACE, Suit.CLUBS), new Card(Rank.KING, Suit.CLUBS), 
                        new Card(Rank.QUEEN, Suit.CLUBS), new Card(Rank.JACK, Suit.DIAMONDS),
                        new Card(Rank.TEN, Suit.HEARTS))), Set.copyOf(result.cards()));
    }

    @Test
    void testAlmostStraight() {
        final List<Card> cards = new ArrayList<>();
        final int expectedSize = 1;
        cards.add(new Card(Rank.TWO, Suit.CLUBS));
        cards.add(new Card(Rank.THREE, Suit.CLUBS));
        cards.add(new Card(Rank.FOUR, Suit.CLUBS));
        cards.add(new Card(Rank.FIVE, Suit.DIAMONDS));
        cards.add(new Card(Rank.SEVEN, Suit.HEARTS));
        final EvaluationResult result = play.evaluate(cards);
        assertEquals(HandType.HIGH_CARD, result.handType());
        assertEquals(expectedSize, result.cards().size());
        assertEquals(List.of(new Card(Rank.SEVEN, Suit.HEARTS)), result.cards());
    }

    @Test
    void testStraightFlush() {
        final List<Card> cards = new ArrayList<>();
        final int expectedSize = 5;
        cards.add(new Card(Rank.TWO, Suit.CLUBS));
        cards.add(new Card(Rank.THREE, Suit.CLUBS));
        cards.add(new Card(Rank.FOUR, Suit.CLUBS));
        cards.add(new Card(Rank.FIVE, Suit.CLUBS));
        cards.add(new Card(Rank.SIX, Suit.CLUBS));
        final EvaluationResult result = play.evaluate(cards);
        assertEquals(HandType.STRAIGHT_FLUSH, result.handType());
        assertEquals(expectedSize, result.cards().size());
        assertEquals(Set.copyOf(List.of(new Card(Rank.TWO, Suit.CLUBS), new Card(Rank.THREE, Suit.CLUBS), 
                        new Card(Rank.FOUR, Suit.CLUBS), new Card(Rank.FIVE, Suit.CLUBS),
                        new Card(Rank.SIX, Suit.CLUBS))), Set.copyOf(result.cards()));
    }

    @Test
    void testStraightFlushLowAce() {
        final List<Card> cards = new ArrayList<>();
        final int expectedSize = 5;
        cards.add(new Card(Rank.TWO, Suit.CLUBS));
        cards.add(new Card(Rank.THREE, Suit.CLUBS));
        cards.add(new Card(Rank.FOUR, Suit.CLUBS));
        cards.add(new Card(Rank.FIVE, Suit.CLUBS));
        cards.add(new Card(Rank.ACE, Suit.CLUBS));
        final EvaluationResult result = play.evaluate(cards);
        assertEquals(HandType.STRAIGHT_FLUSH, result.handType());
        assertEquals(expectedSize, result.cards().size());
        assertEquals(Set.copyOf(List.of(new Card(Rank.TWO, Suit.CLUBS), new Card(Rank.THREE, Suit.CLUBS), 
                        new Card(Rank.FOUR, Suit.CLUBS), new Card(Rank.FIVE, Suit.CLUBS),
                        new Card(Rank.ACE, Suit.CLUBS))), Set.copyOf(result.cards()));
    }

    @Test
    void testStraighFlushtHighAce() {
        final List<Card> cards = new ArrayList<>();
        final int expectedSize = 5;
        cards.add(new Card(Rank.ACE, Suit.CLUBS));
        cards.add(new Card(Rank.KING, Suit.CLUBS));
        cards.add(new Card(Rank.QUEEN, Suit.CLUBS));
        cards.add(new Card(Rank.JACK, Suit.CLUBS));
        cards.add(new Card(Rank.TEN, Suit.CLUBS));
        final EvaluationResult result = play.evaluate(cards);
        assertEquals(HandType.STRAIGHT_FLUSH, result.handType());
        assertEquals(expectedSize, result.cards().size());
        assertEquals(Set.copyOf(List.of(new Card(Rank.ACE, Suit.CLUBS), new Card(Rank.KING, Suit.CLUBS), 
                        new Card(Rank.QUEEN, Suit.CLUBS), new Card(Rank.JACK, Suit.CLUBS),
                        new Card(Rank.TEN, Suit.CLUBS))), Set.copyOf(result.cards()));
    }
}
