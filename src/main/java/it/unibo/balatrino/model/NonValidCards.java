package it.unibo.balatrino.model;

/**
 * Class that extend Exception used for all
 * the things the domain don't permit like
 * discarding 0 cards or play 6 cards at once.
 * 
 */
public class NonValidCards extends Exception{

    /**
     * Costructor to throw the exception with 
     * a given message.
     * 
     * @param message is the message for the player
     */
    public NonValidCards(final String message) {
        super(message);
    }
}
