package papas.models;

public interface BurgerItem {
    /**
     * Gets the display name of the item.
     * 
     * @return The item's name.
     */
    String getName();

    /**
     * Gets the price of the item.
     * 
     * @return The item's price in cents.
     */
    int getPrice();
}
