package papas.models;

import java.util.List;

public class ScoreCalculator {

    /**
     * Compares the built burger with the expected order and returns a score from 0 to 100.
     * @param order The expected order from the customer
     * @param builtBurger The burger actually built by the player
     * @return Score out of 100
     */
    public static int calculateScore(Order order, Burger builtBurger) {
        List<BurgerItem> expectedItems = order.getExpectedBurger().getItems();
        List<BurgerItem> builtItems = builtBurger.getItems();
        
        if (builtItems.isEmpty() && expectedItems.isEmpty()) {
            return 100; // Edge case
        }
        
        if (builtItems.isEmpty() && !expectedItems.isEmpty()) {
            return 0; // Missed everything
        }

        int score = 100;
        int maxItems = Math.max(expectedItems.size(), builtItems.size());
        int penaltyPerMistake = 100 / (maxItems + 1); // rough penalty scaling

        // Check each item slot in sequence
        for (int i = 0; i < maxItems; i++) {
            if (i >= builtItems.size()) {
                // Player forgot items at the top
                score -= penaltyPerMistake;
            } else if (i >= expectedItems.size()) {
                // Player added extra stuff at the top
                score -= penaltyPerMistake;
            } else {
                BurgerItem expected = expectedItems.get(i);
                BurgerItem built = builtItems.get(i);
                
                // Compare item names basic
                if (expected instanceof Ingredient && built instanceof Ingredient) {
                    if (expected != built) {
                        score -= penaltyPerMistake; // Wrong ingredient in this position
                    }
                } else if (expected instanceof Patty && built instanceof Patty) {
                    Patty expectedPatty = (Patty) expected;
                    Patty builtPatty = (Patty) built;
                    
                    if (expectedPatty.getType() != builtPatty.getType()) {
                        score -= penaltyPerMistake; // Wrong meat
                    }
                    
                    // Grade the cook state
                    if (builtPatty.getCookState() == CookState.RAW || builtPatty.getCookState() == CookState.OVERCOOKED) {
                        score -= (penaltyPerMistake * 2); // Heavy penalty for raw or burnt
                    } else if (builtPatty.getCookState() == CookState.UNDERCOOKED) {
                        score -= (penaltyPerMistake / 2); // Slight penalty
                    }
                } else {
                    // Type mismatch entirely
                    score -= penaltyPerMistake;
                }
            }
        }
        
        return Math.max(0, Math.min(score, 100)); // clamp between 0 and 100
    }
}
