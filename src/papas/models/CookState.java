package papas.models;

public enum CookState {
    RAW("Raw"),
    UNDERCOOKED("Undercooked"),
    PERFECT("Perfect"),
    OVERCOOKED("Overcooked");

    private final String name;

    CookState(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
