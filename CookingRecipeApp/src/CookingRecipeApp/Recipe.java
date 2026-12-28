package CookingRecipeApp;

public class Recipe {
    private int id;
    private String name;
    private String ingredients;
    private String nutrition;
    private String timeTaken;
    private String instructions;
    private String imagePath;

    
    public Recipe(int id, String name, String ingredients, String nutrition, 
                 String timeTaken, String instructions, String imagePath) {
        this.id = id;
        this.name = name;
        this.ingredients = ingredients;
        this.nutrition = nutrition;
        this.timeTaken = timeTaken;
        this.instructions = instructions;
        this.imagePath = imagePath;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getIngredients() {
        return ingredients;
    }

    public String getNutrition() {
        return nutrition;
    }

    public String getTimeTaken() {
        return timeTaken;
    }

    public String getInstructions() {
        return instructions;
    }

    public String getImagePath() {
        return imagePath;
    }

    
    @Override
    public String toString() {
        return "Recipe{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", ingredients='" + ingredients + '\'' +
                ", nutrition='" + nutrition + '\'' +
                ", timeTaken='" + timeTaken + '\'' +
                ", instructions='" + instructions + '\'' +
                ", imagePath='" + imagePath + '\'' +
                '}';
    }
}