package it.unibo.balatrino.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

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
}
