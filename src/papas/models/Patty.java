package papas.models;

public class Patty implements BurgerItem {
    private final PattyType type;
    private CookState state;
    private boolean isFlipped;

    public Patty(PattyType type) {
        this.type = type;
        this.state = CookState.RAW;
        this.isFlipped = false;
    }

    public void setCookState(CookState state) {
        this.state = state;
    }

    public CookState getCookState() {
        return state;
    }

    public PattyType getType() {
        return type;
    }

    public void flip() {
        this.isFlipped = true;
    }

    public boolean isFlipped() {
        return isFlipped;
    }

    @Override
    public String getName() {
        return state.getName() + " " + type.getName();
    }

    @Override
    public int getPrice() {
        return type.getBasePrice();
    }

    @Override
    public String getSpritePath() {
        // We will add patty sprites in a future update if requested
        return null;
    }
}
