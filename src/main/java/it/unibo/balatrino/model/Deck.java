package it.unibo.balatrino.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Deck {

    private final List<Card> deck = new ArrayList<>();
    
    public Deck() {
        for (Suit suit : Suit.values()) {
            for (Rank rank : Rank.values()) {
                final Card card = new Card(rank, suit);
                deck.add(card);
            }
        }
    }

    public void shuffle(final int seed) {
        Collections.shuffle(deck, new Random(seed));
    }
}