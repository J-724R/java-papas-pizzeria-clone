package papas.models;

public enum Ingredient implements BurgerItem {
    BUN_BOTTOM("Bottom Bun"),
    CHEESE("Cheese"),
    LETTUCE("Lettuce"),
    TOMATO("Tomato"),
    ONION("Onion"),
    PICKLES("Pickles"),
    KETCHUP("Ketchup"),
    MUSTARD("Mustard"),
    MAYO("Mayo"),
    BUN_TOP("Top Bun");

    private final String name;

    Ingredient(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }
}
