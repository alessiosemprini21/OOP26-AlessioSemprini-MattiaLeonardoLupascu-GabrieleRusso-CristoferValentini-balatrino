package it.unibo.balatrino.model;

/**
 * Enum that represent all the rank
 * possible for a card and their chips value.
 */
public enum Rank {
    ACE("A", 11),
    TWO("2", 2),
    THREE("3", 3),
    FOUR("4", 4),
    FIVE("5", 5),
    SIX("6", 6),
    SEVEN("7", 7),
    EIGHT("8", 8),
    NINE("9", 9),
    TEN("10", 10),
    JACK("J", 10),
    QUEEN("Q", 10),
    KING("K", 10);

    private final String rank;
    private final int chip;

    Rank(final String rank, final int chip) {
        this.rank = rank;
        this.chip = chip;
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

}
