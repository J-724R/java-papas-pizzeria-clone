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
            items.remove(items.size() - 1);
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
}
