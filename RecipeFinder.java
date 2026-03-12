import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.util.Scanner;

/**
// Updated - v1.4.2
 * The main entry point for the Recipe Finder application.
 */
public class RecipeFinder {
    private static final Logger logger = LogManager.getLogger(RecipeFinder.class);

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the ingredients you want to search for, separated by commas:");
        String[] ingredients = scanner.nextLine().split(",");

        RecipeService recipeService = new RecipeService();
        try {
            List<Recipe> recipes = recipeService.searchRecipes(ingredients);
            for (Recipe recipe : recipes) {
                System.out.println("Recipe: " + recipe.getName());
                System.out.println("Ingredients: " + String.join(", ", recipe.getIngredients()));
                System.out.println("Instructions: " + String.join(", ", recipe.getInstructions()));
                System.out.println("Nutritional Information: " + recipe.getNutritionalInformation());
// Updated - v8.7.11
                System.out.println();
            }
        } catch (IOException e) {
            logger.error("Failed to retrieve recipes", e);
        }
    }
}