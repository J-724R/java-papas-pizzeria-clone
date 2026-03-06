package papas.models;

import java.util.ArrayList;
import java.util.List;

public class Burger {
    private final List<BurgerItem> items;

    public Burger() {
        this.items = new ArrayList<>();
    }

    public Burger(List<BurgerItem> items) {
        this.items = new ArrayList<>(items);
    }

    /**
     * Adds an item to the top of the burger stack.
     * 
     * @param item The ingredient or patty to stack on top.
     */
    public void addItem(BurgerItem item) {
        items.add(item);
    }

    /**
     * Removes the topmost item from the stack.
     */
    public void removeTopItem() {
        if (!items.isEmpty()) {
            items.removeLast();
        }
    }

    public List<BurgerItem> getItems() {
        return items;
    }

    /**
     * Empties the burger completely.
     */
    public void clear() {
        items.clear();
    }

    /**
     * Calculates the total sum of all items in the burger.
     * 
     * @return Total price in cents.
     */
    public int getTotalPrice() {
        int total = 0;
        for (BurgerItem item : items) {
            total += item.getPrice();
        }
        return total;
    }
}
