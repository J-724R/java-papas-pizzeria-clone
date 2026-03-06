package papas.models;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Menu {
    private static final List<Recipe> recipes = new ArrayList<>();
    private static final Random random = new Random();

    static {
        // 1. The Classic Beef
        recipes.add(createRecipe("The Classic Beef",
                Ingredient.BUN_BOTTOM, new Patty(PattyType.BEEF), Ingredient.CHEESE,
                Ingredient.LETTUCE, Ingredient.TOMATO, Ingredient.KETCHUP, Ingredient.BUN_TOP));

        // 2. The Chicken Sandwich
        recipes.add(createRecipe("The Chicken Sandwich",
                Ingredient.BUN_BOTTOM, new Patty(PattyType.CHICKEN), Ingredient.MAYO,
                Ingredient.LETTUCE, Ingredient.PICKLES, Ingredient.BUN_TOP));

        // 3. Double Pork Trouble
        recipes.add(createRecipe("Double Pork Trouble",
                Ingredient.BUN_BOTTOM, new Patty(PattyType.PORK), Ingredient.CHEESE,
                new Patty(PattyType.PORK), Ingredient.CHEESE, Ingredient.MUSTARD, Ingredient.BUN_TOP));

        // 4. Veggie Delight (No meat, extra veggies)
        recipes.add(createRecipe("Veggie Delight",
                Ingredient.BUN_BOTTOM, Ingredient.LETTUCE, Ingredient.TOMATO, Ingredient.ONION,
                Ingredient.PICKLES, Ingredient.MAYO, Ingredient.BUN_TOP));

        // 5. The Plain Jane
        recipes.add(createRecipe("The Plain Jane",
                Ingredient.BUN_BOTTOM, new Patty(PattyType.BEEF), Ingredient.BUN_TOP));

        // 6. The Monster
        recipes.add(createRecipe("The Monster",
                Ingredient.BUN_BOTTOM, new Patty(PattyType.BEEF), Ingredient.CHEESE,
                new Patty(PattyType.CHICKEN), Ingredient.CHEESE, new Patty(PattyType.PORK),
                Ingredient.BUN_TOP));

        // 7. Sweet & Sour Pork
        recipes.add(createRecipe("Sweet & Sour Pork",
                Ingredient.BUN_BOTTOM, new Patty(PattyType.PORK), Ingredient.PICKLES,
                Ingredient.ONION, Ingredient.KETCHUP, Ingredient.BUN_TOP));

        // Let's fix #7 to use standard ingredients
        recipes.set(6, createRecipe("Tangy Pork",
                Ingredient.BUN_BOTTOM, new Patty(PattyType.PORK), Ingredient.ONION,
                Ingredient.MUSTARD, Ingredient.PICKLES, Ingredient.BUN_TOP));

        // 8. The Everything
        recipes.add(createRecipe("The Everything",
                Ingredient.BUN_BOTTOM, new Patty(PattyType.BEEF), Ingredient.CHEESE,
                Ingredient.LETTUCE, Ingredient.TOMATO, Ingredient.ONION, Ingredient.PICKLES,
                Ingredient.KETCHUP, Ingredient.MUSTARD, Ingredient.MAYO, Ingredient.BUN_TOP));
    }

    private static Recipe createRecipe(String name, BurgerItem... items) {
        Burger template = new Burger(Arrays.asList(items));
        // Note: The template patties should ideally be PERFECT for a recipe
        for (BurgerItem item : template.getItems()) {
            if (item instanceof Patty) {
                ((Patty) item).setCookState(CookState.PERFECT);
            }
        }
        return new Recipe(name, template);
    }

    public static Recipe getRandomRecipe() {
        return recipes.get(random.nextInt(recipes.size()));
    }

    public static List<Recipe> getAllRecipes() {
        return new ArrayList<>(recipes);
    }
}
