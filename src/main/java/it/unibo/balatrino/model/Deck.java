package it.unibo.balatrino.model;

import java.util.ArrayList;
import java.util.List;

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
}