package it.unibo.balatrino.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.Random;

/**
 * Class that describes the deck which contains 52 cards
 * and all the action that it performs.
 */
public class Deck {
    private final List<Card> cardsList = new ArrayList<>();

    /**
     * Constructor for the deck, initialize a deck
     * of 52 cards of all suit and rank.
     */
    public Deck() {
        for (final Suit suit : Suit.values()) {
            for (final Rank rank : Rank.values()) {
                final Card card = new Card(rank, suit);
                cardsList.add(card);
            }
        }
    }

    /**
     * Shuffle the deck in a determined way based on a seed.
     * 
     * @param seed represent the seed of the current game
     */
    public void shuffle(final int seed) {
        Collections.shuffle(cardsList, new Random(seed));
    }

    /**
     * Method to draw a card from the deck.
     * 
     * @return Optional empty if the deck is empty
     *     or a card if the deck is not empty
     */
    public Optional<Card> draw() {
        if (cardsList.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(cardsList.removeFirst());
    }
}
