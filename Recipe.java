/**
 * Represents a recipe.
 */
public class Recipe {
    private String id;
    private String name;
    private String[] ingredients;
    private String[] instructions;
    private String nutritionalInformation;

    public Recipe(String id, String name, String[] ingredients, String[] instructions, String nutritionalInformation) {
        this.id = id;
        this.name = name;
        this.ingredients = ingredients;
        this.instructions = instructions;
        this.nutritionalInformation = nutritionalInformation;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String[] getIngredients() {
        return ingredients;
    }

    public String[] getInstructions() {
        return instructions;
    }

    public String getNutritionalInformation() {
        return nutritionalInformation;
    }
}