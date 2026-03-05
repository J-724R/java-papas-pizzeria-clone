package papas.models;

public class Order {
    private final Customer customer;
    private final Burger expectedBurger;
    private final int timeLimitSeconds;

    public Order(Customer customer, Burger expectedBurger, int timeLimitSeconds) {
        this.customer = customer;
        this.expectedBurger = expectedBurger;
        this.timeLimitSeconds = timeLimitSeconds;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Burger getExpectedBurger() {
        return expectedBurger;
    }

    public int getTimeLimitSeconds() {
        return timeLimitSeconds;
    }
}
