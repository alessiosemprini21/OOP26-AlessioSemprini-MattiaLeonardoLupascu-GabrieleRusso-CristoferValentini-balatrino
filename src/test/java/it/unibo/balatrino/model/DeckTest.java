package it.unibo.balatrino.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
/**
 * Simple test for {@link it.unibo.balatrino.model.Deck}.
 */
public class DeckTest {
    
    private Deck deck;

    @Test
    void testDraw() {
        deck = new Deck();
        final List<Card> cardsDrawed = new ArrayList<>();
        for (int i = 0; i < 52; i++) {
            cardsDrawed.add(deck.draw().orElseThrow());
        }
        assertTrue(deck.draw().isEmpty());
        assertEquals(cardsDrawed.size(), 52);
        assertEquals(new HashSet<Card>(cardsDrawed).size(), cardsDrawed.size());
    }

    private List<Card> shuffleBySeed(final int seed) {
        deck = new Deck();
        deck.shuffle(seed);
        final List<Card> cardsDrawed = new ArrayList<>();
        for (int i = 0; i < 52; i++) {
            cardsDrawed.add(deck.draw().orElseThrow());
        }
        return cardsDrawed;
    }

    @Test
    void testSameSeed() {
        assertEquals(shuffleBySeed(1), shuffleBySeed(1));
    }

    @Test
    void testDifferentSeed() {
        assertNotEquals(shuffleBySeed(1), shuffleBySeed(2));
    }
}
