package papas.models;

public enum Ingredient implements BurgerItem {
    BUN_BOTTOM("Bottom Bun", 50),
    CHEESE("Cheese", 75),
    LETTUCE("Lettuce", 25),
    TOMATO("Tomato", 30),
    ONION("Onion", 20),
    PICKLES("Pickles", 25),
    KETCHUP("Ketchup", 10),
    MUSTARD("Mustard", 10),
    MAYO("Mayo", 15),
    BUN_TOP("Top Bun", 50);

    private final String name;
    private final int price;

    Ingredient(String name, int price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getPrice() {
        return price;
    }
}
