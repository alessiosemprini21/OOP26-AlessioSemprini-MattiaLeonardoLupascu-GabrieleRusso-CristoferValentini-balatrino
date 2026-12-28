package it.unibo.balatrino.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Class that represent the hand
 * of the player in the game.
 */
public class Hand {

    private static final int HAND_SIZE = 8;
    private final List<Card> cards = new ArrayList<>();
    private final Deck deck;

    /**
     * Given a deck it makes the hand
     * to start the game.
     * 
     * @param deck is an already shuffled deck
     */
    public Hand(final Deck deck) {
        Objects.requireNonNull(deck);
        this.deck = deck;
        refillHand();
    }

    /**
     * Method to fill the hand until the 
     * hand size reach the max or the 
     * deck finish.
     */
    private void refillHand() {
        while (cards.size() < HAND_SIZE) {
            final Optional<Card> cardDrawed = deck.draw();
            if (cardDrawed.isEmpty()) {
                return;
            }
            cards.add(cardDrawed.get());
        }
    }

    /**
     * Method to get the current cards
     * in the hand of the player.
     * 
     * @return a list of the cards
     *     in the hand of the player
     */
    public List<Card> getHand() {
        return List.copyOf(cards);
    }
}
