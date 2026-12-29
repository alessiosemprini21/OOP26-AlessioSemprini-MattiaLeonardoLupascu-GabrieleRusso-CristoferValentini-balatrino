package it.unibo.balatrino.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

/**
 * Simple test for {@link it.unibo.balatrino.model.Hand}.
 */

final class HandTest {

    private static final int DECK_SIZE = 52;
    private final Deck deck = new Deck();
    private Hand hand;

    @BeforeEach
    void setUp() {
        deck.shuffle(1);
        hand = new Hand(deck);
    }

    @Test
    void testFullHand() {
        assertEquals(8, hand.getHand().size());
    }

    @Test
    void testValidPlay() throws NonValidCards {
        final List<Card> cards = hand.getHand();
        final List<Card> validPlay = new ArrayList<>();
        validPlay.add(cards.get(1));
        validPlay.add(cards.get(2));
        assertEquals(validPlay, hand.play(validPlay));
        assertEquals(8, hand.getHand().size());
        assertFalse(hand.getHand().contains(cards.get(1)));
        assertFalse(hand.getHand().contains(cards.get(2)));
    }

    @Test
    void testNonValidPlay() throws NonValidCards {
        final List<Card> beforePlay = hand.getHand();
        assertThrows(NonValidCards.class, () -> hand.play(null));
        assertEquals(beforePlay, hand.getHand());
        final List<Card> emptyList = new ArrayList<>();
        assertThrows(NonValidCards.class, () -> hand.play(emptyList));
        assertEquals(beforePlay, hand.getHand());
        for (final Card card : hand.getHand()) {
            emptyList.add(card);
        }
        assertThrows(NonValidCards.class, () -> hand.play(emptyList));
        assertEquals(beforePlay, hand.getHand());
        final List<Card> duplicateList = new ArrayList<>();
        duplicateList.add(hand.getHand().getFirst());
        duplicateList.add(hand.getHand().getFirst());
        assertThrows(NonValidCards.class, () -> hand.play(duplicateList));
        assertEquals(beforePlay, hand.getHand());
        final Card card = new Card(Rank.ACE, Suit.SPADES);
        final List<Card> nonHandCard = new ArrayList<>();
        nonHandCard.add(card);
        assertThrows(NonValidCards.class, () -> hand.play(nonHandCard));
        assertEquals(beforePlay, hand.getHand());
    }

    @Test
    void testValidDiscard() throws NonValidCards {
        final List<Card> cards = hand.getHand();
        final List<Card> validDiscard = new ArrayList<>();
        validDiscard.add(cards.get(1));
        validDiscard.add(cards.get(2));
        hand.discard(validDiscard);
        assertEquals(8, hand.getHand().size());
        assertFalse(hand.getHand().contains(cards.get(1)));
        assertFalse(hand.getHand().contains(cards.get(2)));
    }

    @Test
    void testNonValidDiscard() {
        final List<Card> beforeDiscard = hand.getHand();
        assertThrows(NonValidCards.class, () -> hand.discard(null));
        assertEquals(beforeDiscard, hand.getHand());
        final List<Card> emptyList = new ArrayList<>();
        assertThrows(NonValidCards.class, () -> hand.discard(emptyList));
        assertEquals(beforeDiscard, hand.getHand());
        for (final Card card : hand.getHand()) {
            emptyList.add(card);
        }
        assertThrows(NonValidCards.class, () -> hand.discard(emptyList));
        assertEquals(beforeDiscard, hand.getHand());
        final List<Card> duplicateList = new ArrayList<>();
        duplicateList.add(hand.getHand().getFirst());
        duplicateList.add(hand.getHand().getFirst());
        assertThrows(NonValidCards.class, () -> hand.discard(duplicateList));
        assertEquals(beforeDiscard, hand.getHand());
        final Card card = new Card(Rank.ACE, Suit.SPADES);
        final List<Card> nonHandCard = new ArrayList<>();
        nonHandCard.add(card);
        assertThrows(NonValidCards.class, () -> hand.discard(nonHandCard));
        assertEquals(beforeDiscard, hand.getHand());
    }

    @Test
    void testFinishedDeck() throws NonValidCards {
        int cardsCount = 0;
        for (int i = 0; i < (DECK_SIZE - hand.getHand().size()); i++) {
            final List<Card> discardList = new ArrayList<>();
            discardList.add(hand.getHand().getFirst());
            hand.discard(discardList);
            cardsCount++;
        }
        while (!hand.getHand().isEmpty()) {
            final List<Card> discardList = new ArrayList<>();
            discardList.add(hand.getHand().getFirst());
            hand.discard(discardList);
            cardsCount++;
        }
        assertTrue(hand.getHand().isEmpty());
        assertEquals(DECK_SIZE, cardsCount);
    }
}
