package it.unibo.balatrino.model;

/**
 * A Class that describes a generic french card with
 * his suit and rank.
 * 
 */
public class Card {
    private final Rank rank;
    private final Suit suit;

    /**
     * Constructor for a generic card.
     * 
     * @param rank represent the rank of the card
     * @param suit represent the suit of the card
     */
    public Card(final Rank rank, final Suit suit) {
        this.rank = rank;
        this.suit = suit;
    }

    /**
     * Method to get the rank of a card.
     * 
     * @return the Rank of the card
     */
    public Rank getRank() {
        return this.rank;
    }

    /**
     * Method to get the suit of a card.
     * 
     * @return the Suit of the card
     */
    public Suit getSuit() {
        return this.suit;
    }

    /**
     * Implemented a new toString for the generic card.
     * 
     * @see java.lang.Object#toString()
     */
    @Override
    public String toString() {
        return rank.getRank() + " of " + suit.getSuit();
    }

    /**
     * Implemented a new equals for the generic card.
     * 
     * @see java.lang.Object#equals(java.lang.Object)
     */
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || other.getClass() != this.getClass()) {
            return false;
        }
        final Card otherCard = (Card) other;
        return this.rank == otherCard.rank && this.suit == otherCard.suit;
    }

    /**
     * Implemented a new hashCode for the generic card.
     * 
     * @see java.lang.Object#hashCode()
     */
    @Override
    public int hashCode() {
        return rank.hashCode() + suit.hashCode();
    }

}
