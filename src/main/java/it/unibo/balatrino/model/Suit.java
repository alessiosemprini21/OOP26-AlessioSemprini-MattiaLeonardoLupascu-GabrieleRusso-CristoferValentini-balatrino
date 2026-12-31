package it.unibo.balatrino.model;

/**
 * Enum that represent all the possible
 * suit for a card.
 */
public enum Suit {
    CLUBS("Clubs"),
    DIAMONDS("Diamonds"),
    HEARTS("Hearts"),
    SPADES("Spades");

    private final String suit;

    Suit(final String suit) {
        this.suit = suit;
    }

    /**
     * Method to get the suit of a card.
     * 
     * @return the suit of the card as a String
     */
    public String getSuit() {
        return this.suit;
    }

}
