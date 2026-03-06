package papas.models;

public class Recipe {
    private final String name;
    private final Burger templateBurger;

    public Recipe(String name, Burger templateBurger) {
        this.name = name;
        this.templateBurger = templateBurger;
    }

    public String getName() {
        return name;
    }

    public Burger getTemplateBurger() {
        return templateBurger;
    }

    public int getPrice() {
        return templateBurger.getTotalPrice();
    }
}
