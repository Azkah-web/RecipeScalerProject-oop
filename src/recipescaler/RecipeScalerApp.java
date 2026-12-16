package recipescaler;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RecipeScalerApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Recipe> recipes = createSampleRecipes();

        while (true) {
            System.out.println("\n--- Recipe & Ingredient Scaler ---");
            for (int i = 0; i < recipes.size(); i++) {
                System.out.println((i + 1) + ". " + recipes.get(i).getName());
            }
            System.out.println((recipes.size() + 1) + ". Exit");
            System.out.print("Choose a recipe number: ");

            int choice;
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
            } else {
                System.out.println("Please enter a valid number.");
                scanner.next();
                continue;
            }

            if (choice == recipes.size() + 1) {
                System.out.println("Exiting Recipe & Ingredient Scaler.");
                break;
            }

            if (choice < 1 || choice > recipes.size()) {
                System.out.println("Invalid choice. Try again.");
                continue;
            }

            Recipe selectedRecipe = recipes.get(choice - 1);

            System.out.print("Enter target number of servings: ");
            int targetServings;
            if (scanner.hasNextInt()) {
                targetServings = scanner.nextInt();
                scanner.nextLine();
            } else {
                System.out.println("Please enter a valid integer for servings.");
                scanner.next();
                continue;
            }

            if (targetServings <= 0) {
                System.out.println("Servings must be greater than 0.");
                continue;
            }

            selectedRecipe.displayScaledRecipe(targetServings);

            System.out.print("\nDo you want to check if you have enough ingredients? (yes/no): ");
            String checkReply = scanner.nextLine().trim().toLowerCase();

            if (checkReply.equals("yes") || checkReply.equals("y")) {
                List<Double> availableAmounts = new ArrayList<>();
                for (Ingredient item : selectedRecipe.getIngredients()) {
                    System.out.print("Enter available " + item.getName() + " (" + item.getUnit() + "): ");
                    while (!scanner.hasNextDouble()) {
                        System.out.print("Enter a valid number for " + item.getName() + ": ");
                        scanner.next();
                    }
                    availableAmounts.add(scanner.nextDouble());
                }
                scanner.nextLine();
                selectedRecipe.checkAvailability(targetServings, availableAmounts);
            }
        }

        scanner.close();
    }private static List<Recipe> createSampleRecipes() {
        List<Recipe> list = new ArrayList<>();

        DrinkRecipe chai = new DrinkRecipe("Doodh Patti Chai", 1, true);
        chai.addIngredient(new Ingredient("Milk", "ml", 150));
        chai.addIngredient(new Ingredient("Water", "ml", 50));
        chai.addIngredient(new Ingredient("Tea Leaves", "tsp", 1.5));
        chai.addIngredient(new Ingredient("Sugar", "tsp", 2));
        list.add(chai);

        Recipe pasta = new Recipe("Creamy Pasta", 1);
        pasta.addIngredient(new Ingredient("Pasta", "g", 100));
        pasta.addIngredient(new Ingredient("Cream", "ml", 60));
        pasta.addIngredient(new Ingredient("Cheese", "g", 30));
        list.add(pasta);

        BakingRecipe brownies = new BakingRecipe("Chocolate Brownies", 1, 180);
        brownies.addIngredient(new Ingredient("Dark Chocolate", "g", 50));
        brownies.addIngredient(new Ingredient("Flour", "g", 40));
        brownies.addIngredient(new Ingredient("Sugar", "g", 45));
        brownies.addIngredient(new Ingredient("Butter", "g", 35));
        list.add(brownies);

        return list;
    }
}