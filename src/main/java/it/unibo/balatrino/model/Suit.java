package it.unibo.balatrino.model;

/**
 * Enum that represent all the possible
 * suit for a card.
 */
public enum Suit {
    CLUBS("Clubs"), //fiori
    DIAMONDS("Diamonds"), //Quadri
    HEARTS("Hearts"), //cuori
    SPADES("Spades"); //picche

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
