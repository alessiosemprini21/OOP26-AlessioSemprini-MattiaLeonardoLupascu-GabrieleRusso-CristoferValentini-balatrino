package it.unibo.balatrino.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Class that represent the hand
 * of the player in the game.
 */
public class Hand {

    private static final int HAND_SIZE = 8;
    private static final int MAX_PLAY = 5;
    private static final int MAX_DISCARD = 3;
    private final List<Card> cards = new ArrayList<>();
    private Deck deck;

    public Hand(final Deck deck) {
        
    }

}
