package it.unibo.balatrino.model;

public class Card {
    
    private final Rank rank;
    private final Suit suit;

    public Card(final Rank rank, final Suit suit) {
        this.rank = rank;
        this.suit = suit;
    }

    public Rank getRank() {
        return this.rank;
    }

    public Suit getSuit() {
        return this.suit;
    }

    @Override
    public String toString() {
        return rank.getRank() + " of " + suit.getSuit();
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || other.getClass() != Card.class) {
            return false;
        }
        final Card otherCard = (Card)other;
        return this.rank == otherCard.rank && this.suit == otherCard.suit;
    }

    @Override
    public int hashCode() {
        return rank.hashCode() + suit.hashCode();
    }

}