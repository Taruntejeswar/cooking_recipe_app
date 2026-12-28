package CookingRecipeApp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.swing.*;

public class SearchResult {
    private String[] allIngredients;
    private ArrayList<String> ingredients;
    
    SearchResult(ArrayList<String> ingredients, String[] allIngredients) {
        this.ingredients = ingredients;
        this.allIngredients = allIngredients;
    }
    
    void Search() {
        try {
            Conn con = new Conn();
            
            // Build JSON array string safely
            StringBuilder jsonArray = new StringBuilder("[");
            for (int i = 0; i < ingredients.size(); i++) {
                if (i > 0) {
                    jsonArray.append(",");
                }
                jsonArray.append("\"").append(ingredients.get(i).toLowerCase()).append("\"");
            }
            jsonArray.append("]");
            
            // Use parameterized query
            String sql = "SELECT * FROM Recipes WHERE JSON_CONTAINS(LOWER(ingredients), ?)";
            PreparedStatement st = con.c.prepareStatement(sql);
            st.setString(1, jsonArray.toString());
            
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("Recipe_ID");
                String recipe_name = rs.getString("recipe_name");
                String ingreds = rs.getString("ingredients");
                String nutrition = rs.getString("nutrition");
                String time_taken = rs.getString("time_taken");
                String instructions = rs.getString("instructions");
                String image_path = rs.getString("image_path");
                
                System.out.println("Recipe: " + recipe_name);
                System.out.println("Ingredients: " + ingreds);
            }
        }
        catch(Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error searching recipes: " + e.getMessage());
        }
    }
}