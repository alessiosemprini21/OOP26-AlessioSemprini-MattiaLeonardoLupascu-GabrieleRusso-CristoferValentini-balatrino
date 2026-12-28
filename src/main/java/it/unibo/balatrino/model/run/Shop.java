package it.unibo.balatrino.model.run;

import java.util.List;

// import the joker

/**
 * Represents the in-game shop where the player can buy and sell jokers.
 */
public interface Shop {

    /**
     * Returns a list of all the available jokers.
     *
     * @return a list of all the available jokers
     */
    List<Joker> getAvailableJokers();

    /**
     * Returns the price of the joker.
     *
     * @param joker to get its price
     * @return the price
     */
    int getPrice(Joker joker);

    /**
     * Changes the offers in the shop.
     */
    void refreshOffers();

    /**
     * Buys a joker.
     *
     * @param joker to buy from the shop
     * @param wallet to get the money from
     */
    void buyJoker(Joker joker, Wallet wallet);

    /**
     * Sells a joker.
     *
     * @param joker to sell
     * @param wallet to add the money
     */
    void sellJoker(Joker joker, Wallet wallet);
}