package it.unibo.balatrino.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Class that represent the hand
 * of the player in the game.
 */
public class Hand {

    private static final int HAND_SIZE = 8;
    private static final int MAX_DISCARD = 3;
    private static final int MAX_PLAY = 5;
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

    /**
     * Method to discard a selected amount
     * of cards from the hand.
     * 
     * @param cardsToDiscard is a list of
     *     all the cards to discard
     * @throws NonValidCards when the list of 
     *     cards to discard is null, when is empty
     *     when you try to discard too much cards,
     *     when you try to discard the same card
     *     more than once or if the card you are
     *     trying to discard is not in the hand
     */
    public void discard(final List<Card> cardsToDiscard) throws NonValidCards {
        if (cardsToDiscard == null) {
            throw new NonValidCards("The list of cards is null");
        }
        if (cardsToDiscard.isEmpty()) {
            throw new NonValidCards("Trying to discard 0 cards");
        }
        if (cardsToDiscard.size() > MAX_DISCARD) {
            throw new NonValidCards("Trying to discard too many cards");
        }
        if (new HashSet<Card>(cardsToDiscard).size() != cardsToDiscard.size()) {
            throw new NonValidCards("Selected the same card more than once");
        }
        for (final Card card : cardsToDiscard) {
            if (!cards.contains(card)) {
                throw new NonValidCards("The cards to discard are not in the hand");
            }
        }
        for (final Card card : cardsToDiscard) {
            cards.remove(card);
        }
        refillHand();
    }

    /**
     * Method to play the selected cards
     * from the hand.
     * 
     * @param cardsPlayed is the list of
     *     the selected cards to play
     * @return a list of all the cards played
     *     to get the score of them
     * @throws NonValidCards when the list of 
     *     cards to play is null, when is empty
     *     when you try to play too much cards,
     *     when you try to play the same card
     *     more than once or if the card you are
     *     trying to play is not in the hand
     */
    public List<Card> play(final List<Card> cardsPlayed) throws NonValidCards {
        if (cardsPlayed == null) {
            throw new NonValidCards("The list of cards is null");
        }
        if (cardsPlayed.isEmpty()) {
            throw new NonValidCards("Trying to play 0 cards");
        }
        if (cardsPlayed.size() > MAX_PLAY) {
            throw new NonValidCards("Trying to play too many cards");
        }
        if (new HashSet<Card>(cardsPlayed).size() != cardsPlayed.size()) {
            throw new NonValidCards("Selected the same card more than once");
        }
        for (final Card card : cardsPlayed) {
            if (!cards.contains(card)) {
                throw new NonValidCards("The cards to play are not in the hand");
            }
        }
        for (final Card card : cardsPlayed) {
            cards.remove(card);
        }
        refillHand();
        return List.copyOf(cardsPlayed);
    }
}
