package it.unibo.balatrino.model;

/**
 * Enum that represent all the rank
 * possible for a card and their chips value.
 */
public enum Rank {
    ACE("A", 11, 13),
    TWO("2", 2, 1),
    THREE("3", 3, 2),
    FOUR("4", 4, 3),
    FIVE("5", 5, 4),
    SIX("6", 6, 5),
    SEVEN("7", 7, 6),
    EIGHT("8", 8, 7),
    NINE("9", 9, 8),
    TEN("10", 10, 9),
    JACK("J", 10, 10),
    QUEEN("Q", 10, 11),
    KING("K", 10, 12);

    private final String rank;
    private final int chip;
    private final int strength;

    Rank(final String rank, final int chip, final int strength) {
        this.rank = rank;
        this.chip = chip;
        this.strength = strength;
    }

    /**
     * Method to get the rank of the card.
     * 
     * @return the rank of the card as a String
     */
    public String getRank() {
        return this.rank;
    }

    /**
     * Method to get the chip value of a card.
     * 
     * @return the chip value of a card as int
     */
    public int getChip() {
        return this.chip;
    }

    /**
     * Method to get the strength card the rank of
     * a card to compare it to others, from the smallest
     * to the biggest.
     * 
     * @return the strength of this rank
     */
    public int getStrength() {
        return this.strength;
    }

}
