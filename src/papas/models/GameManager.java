package papas.models;

import java.util.ArrayList;
import java.util.List;

public class GameManager {
    private int totalScore;
    private int orderCount;
    private final List<Order> activeOrders;

    public GameManager() {
        this.totalScore = 0;
        this.orderCount = 0;
        this.activeOrders = new ArrayList<>();
    }

    public void addOrder(Order order) {
        activeOrders.add(order);
    }

    public List<Order> getActiveOrders() {
        return activeOrders;
    }

    public void completeOrder(Order order, Burger builtBurger) {
        int score = ScoreCalculator.calculateScore(order, builtBurger);
        totalScore += score;
        orderCount++;
        activeOrders.remove(order);
    }

    public int getAverageScore() {
        if (orderCount == 0) return 0;
        return totalScore / orderCount;
    }

    public int getTotalScore() {
        return totalScore;
    }
}
