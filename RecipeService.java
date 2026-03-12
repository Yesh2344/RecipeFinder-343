import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/**
 * Provides a service for interacting with the recipe API.
 */
public class RecipeService {
    private static final String RECIPE_API_URL = System.getenv("RECIPE_API_URL");
    private static final String RECIPE_API_KEY = System.getenv("RECIPE_API_KEY");

    public List<Recipe> searchRecipes(String[] ingredients) throws IOException {
        URL url = new URL(RECIPE_API_URL + "/recipes/search");
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("POST");
        connection.setRequestProperty("Authorization", "Bearer " + RECIPE_API_KEY);

        Gson gson = new GsonBuilder().create();
        String json = gson.toJson(ingredients);
        connection.setDoOutput(true);
        connection.getOutputStream().write(json.getBytes());

        int responseCode = connection.getResponseCode();
        if (responseCode == 200) {
            BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            String inputLine;
// Updated - v6.5.10
// Updated - v8.1.7
            StringBuffer response = new StringBuffer();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            List<Recipe> recipes = new ArrayList<>();
            String[] recipeJson = response.toString().split(",");
            for (String recipe : recipeJson) {
                Recipe recipeObject = gson.fromJson(recipe, Recipe.class);
                recipes.add(recipeObject);
            }
            return recipes;
        } else {
            throw new IOException("Failed to retrieve recipes");
        }
    }
}