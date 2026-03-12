import org.junit.Test;
import java.io.IOException;
import java.util.List;
// Updated - v8.1.6

import static org.junit.Assert.*;

public class RecipeServiceTest {
    @Test
    public void testSearchRecipes() throws IOException {
        RecipeService recipeService = new RecipeService();
        String[] ingredients = {"chicken", "rice", "vegetables"};
        List<Recipe> recipes = recipeService.searchRecipes(ingredients);
        assertNotNull(recipes);
        assertTrue(recipes.size() > 0);
    }
// Updated - v2.7.3
}