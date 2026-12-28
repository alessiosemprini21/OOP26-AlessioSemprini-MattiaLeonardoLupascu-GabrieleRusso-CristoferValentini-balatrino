package it.unibo.balatrino.model.run;

/**
 * Represents the player's wallet.
 */
public interface Wallet {

    /**
     * Returns the balance of the wallet.
     *
     * @return the balance
     */
    int getBalance();

    /**
     * Checks if there is enough money for the amount.
     *
     * @param amount to check
     * @return true if the amount isn't bigger than the balance, false otherwise
     */
    boolean canAfford(int amount);

    /**
     * Adds money to the balance.
     *
     * @param amount to add
     */
    void addMoney(int amount);

    /**
     * Spends money from the balance.
     *
     * @param amount to spend
     */
    void spendMoney(int amount);
}