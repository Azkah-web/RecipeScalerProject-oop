package recipescaler;

import java.util.ArrayList;
import java.util.List;

public class Recipe {
    private String name;
    private int baseServings;
    private List<Ingredient> ingredients;

    public Recipe(String name, int baseServings) {
        this.name = name;
        this.baseServings = baseServings;
        this.ingredients = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public int getBaseServings() {
        return baseServings;
    }

    public List<Ingredient> getIngredients() {
        return ingredients;
    }

    public void addIngredient(Ingredient ingredient) {
        ingredients.add(ingredient);
    }

    public void displayScaledRecipe(int targetServings) {
        System.out.println("\n=== " + name + " (Scaled for " + targetServings + " servings) ===");
        for (Ingredient item : ingredients) {
            double totalQty = item.getScaledQuantity(targetServings);
            System.out.printf("- %s: %.2f %s%n", item.getName(), totalQty, item.getUnit());
        }}

    public void checkAvailability(int targetServings, List<Double> availableAmounts) {
        System.out.println("\nIngredient Availability Check for " + targetServings + " servings:");
        for (int i = 0; i < ingredients.size(); i++) {
            Ingredient item = ingredients.get(i);
            double needed = item.getScaledQuantity(targetServings);
            double available = availableAmounts.get(i);

            if (available >= needed) {
                System.out.printf("  [OK] %s: need %.2f %s, have %.2f %s%n",
                        item.getName(), needed, item.getUnit(), available, item.getUnit());
            } else {
                double shortage = needed - available;
                System.out.printf("  [SHORT] %s: need %.2f %s, have %.2f %s (short by %.2f %s)%n",
                        item.getName(), needed, item.getUnit(), available, item.getUnit(), shortage, item.getUnit());
            }
        }
    }
}