package papas.models;

public enum PattyType {
    BEEF("Beef Patty", 250),
    CHICKEN("Chicken Patty", 200),
    PORK("Pork Patty", 225);

    private final String name;
    private final int basePrice;

    PattyType(String name, int basePrice) {
        this.name = name;
        this.basePrice = basePrice;
    }

    public String getName() {
        return name;
    }

    public int getBasePrice() {
        return basePrice;
    }
}
