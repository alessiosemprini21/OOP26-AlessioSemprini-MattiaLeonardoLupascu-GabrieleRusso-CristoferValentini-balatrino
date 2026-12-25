package it.unibo.balatrino.model;

public enum Suit {
    CLUBS("Clubs"), //fiori
    DIAMONDS("Diamonds"), //Quadri
    HEARTS("Hearts"), //cuori
    SPADES("Spades"); //picche

    private final String suit;

    private Suit(final String suit) {
        this.suit = suit;
    }

    public String getSuit() {
        return this.suit;
    }

}