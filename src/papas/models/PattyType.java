package papas.models;

public enum PattyType {
    BEEF("Beef Patty"),
    CHICKEN("Chicken Patty"),
    PORK("Pork Patty");

    private final String name;

    PattyType(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
