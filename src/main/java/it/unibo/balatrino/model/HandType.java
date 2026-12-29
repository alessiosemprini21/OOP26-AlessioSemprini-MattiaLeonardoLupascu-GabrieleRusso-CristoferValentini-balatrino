package it.unibo.balatrino.model;

/**
 * Enum that represents all the possible hand
 * types of the game and their chips and 
 * multiplier value.
 */
public enum HandType {
    HIGH_CARD("High card", 5, 1),
    PAIR("Pair", 10, 2),
    TWO_PAIR("Two pair", 20, 2),
    THREE_OF_A_KIND("Three of a kind", 30, 3),
    STRAIGHT("Straight", 30, 4),
    FLUSH("Flush", 35, 4),
    FULL_HOUSE("Full house", 40, 4),
    FOUR_OF_A_KIND("Four of a kind", 60, 7),
    STRAIGHT_FLUSH("Straight flush", 100, 8);

    private final String name;
    private final int chipsValue;
    private final int multiplier;

    HandType(final String name, final int value, final int multiplier) {
        this.name = name;
        this.chipsValue = value;
        this.multiplier = multiplier;
    }

    /**
     * Method to get the name of the hand type.
     * 
     * @return a String with the hand type
     */
    public String getName() {
        return this.name;
    }

    /**
     * Method to get the chips value of
     * the hand type.
     * 
     * @return the chips value of the hand type
     *     as an int
     */
    public int getChips() {
        return this.chipsValue;
    }

    /**
     * Method to get the multiplier of
     * the hand type.
     * 
     * @return the multiplier of the hand type
     *     as an int
     */
    public int getMultiplier() {
        return this.multiplier;
    }
}
