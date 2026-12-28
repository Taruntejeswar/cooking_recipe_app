package CookingRecipeApp;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class RecipeDisplayWindow extends JFrame implements ActionListener {
    private ArrayList<String> selectedIngredients;
    private String[] allIngredients;
    private JTextArea ingredientArea;
    private JPanel recipePanel;
    private JButton backButton;
    private MultiIngredientSearchWindow previousWindow;
    private ArrayList<Recipe> l;

    public RecipeDisplayWindow(ArrayList<String> ingredients, MultiIngredientSearchWindow previousWindow, String[] allIngredients) {
        this.selectedIngredients = ingredients;
        this.previousWindow = previousWindow;
        this.allIngredients = allIngredients;
        this.l = this.Search();

        setTitle("Recipes Matching Ingredients");
        setBounds(500, 200, 700, 500);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JPanel bluePanel = new JPanel();
        bluePanel.setLayout(null);
        bluePanel.setBackground(Color.decode("#AF6553"));
        bluePanel.setBounds(0, 0, 700, 50);
        add(bluePanel);

        ingredientArea = new JTextArea();
        ingredientArea.setBounds(0, 50, 250, 500);
        ingredientArea.setEditable(false);
        ingredientArea.setBackground(Color.decode("#FFAF9C"));
        ingredientArea.setFont(new Font("Serif", Font.PLAIN, 16));
        ingredientArea.setBorder(BorderFactory.createCompoundBorder(
                ingredientArea.getBorder(),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        add(ingredientArea);

        StringBuilder sb = new StringBuilder("Selected Ingredients:\n");
        for (String ing : selectedIngredients) {
            sb.append("- ").append(ing).append("\n");
        }
        ingredientArea.setText(sb.toString());
        
        // Recipe Panel setup
        recipePanel = new JPanel();
        recipePanel.setLayout(new BoxLayout(recipePanel, BoxLayout.Y_AXIS));
        recipePanel.setBackground(new Color(255, 192, 192));
        recipePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(recipePanel);
        scrollPane.setBounds(250, 50, 450, 500);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        // Add title
        JLabel titleLabel = new JLabel("Matching recipes:");
        titleLabel.setFont(new Font("Serif", Font.BOLD, 18));
        recipePanel.add(titleLabel);
        recipePanel.add(Box.createVerticalStrut(10));

        // Add clickable recipe names
        int recipeNumber = 1;
        for (Recipe recipe : l) {
            JButton recipeButton = new JButton(recipeNumber + ". " + recipe.getName());
            recipeButton.setAlignmentX(Component.LEFT_ALIGNMENT);
            recipeButton.setBorder(BorderFactory.createEmptyBorder());
            recipeButton.setContentAreaFilled(false);
            recipeButton.setFocusPainted(false);
            recipeButton.setFont(new Font("Serif", Font.PLAIN, 16));
            recipeButton.setForeground(Color.BLUE);
            recipeButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            recipeButton.addActionListener(e -> showRecipeDetails(recipe));
            
            recipePanel.add(recipeButton);
            recipePanel.add(Box.createVerticalStrut(5));
            recipeNumber++;
        }

        backButton = new JButton("<<");
        backButton.setBounds(10, 10, 40, 30);
        backButton.setBackground(Color.decode("#AF6553"));
        backButton.setForeground(Color.WHITE);
        backButton.setBorder(BorderFactory.createEmptyBorder());
        backButton.setFocusPainted(false);
        backButton.addActionListener(this);
        bluePanel.add(backButton);
        
        add(scrollPane);
    }
    
    private void showRecipeDetails(Recipe recipe) {
        JDialog detailsDialog = new JDialog(this, "Recipe Details", true);
        detailsDialog.setSize(500, 400);
        detailsDialog.setLayout(new BorderLayout());

        JTextArea detailsArea = new JTextArea();
        detailsArea.setEditable(false);
        detailsArea.setFont(new Font("Serif", Font.PLAIN, 14));
        detailsArea.setText(
            "Name: " + recipe.getName() + "\n\n" +
            "Ingredients:\n" + recipe.getIngredients() + "\n\n" +
            "Time taken:\n" + recipe.getTimeTaken() + "\n\n" +
            "Nutrition:\n" + recipe.getNutrition()+ "\n\n" +
                    "Instructions:\n" + recipe.getInstructions()
        );
        detailsArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane detailsScrollPane = new JScrollPane(detailsArea);
        detailsDialog.add(detailsScrollPane, BorderLayout.CENTER);

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(e -> detailsDialog.dispose());
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(closeButton);
        detailsDialog.add(buttonPanel, BorderLayout.SOUTH);

        detailsDialog.setLocationRelativeTo(this);
        detailsDialog.setVisible(true);
    }
    
    ArrayList<Recipe> Search() {
        try {
            Conn con = new Conn();
            
            StringBuilder jsonArray = new StringBuilder("[");
            for (int i = 0; i < this.selectedIngredients.size(); i++) {
                if (i > 0) {
                    jsonArray.append(",");
                }
                jsonArray.append("\"").append(selectedIngredients.get(i).toLowerCase()).append("\"");
            }
            jsonArray.append("]");
            
            String sql = "SELECT * FROM Recipes WHERE JSON_CONTAINS(LOWER(ingredients), ?)";
            PreparedStatement st = con.c.prepareStatement(sql);
            st.setString(1, jsonArray.toString());
            
            ArrayList<Recipe> l = new ArrayList<Recipe>();
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("Recipe_ID");
                String recipe_name = rs.getString("recipe_name");
                String ingreds = rs.getString("ingredients");
                String nutrition = rs.getString("nutrition");
                String time_taken = rs.getString("time_taken");
                String instructions = rs.getString("instructions");
                String image_path = rs.getString("image_path");

                l.add(new Recipe(id, recipe_name, ingreds, nutrition, 
                        time_taken, instructions, image_path));
            }
            return(l);
        }
        catch(Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error searching recipes: " + e.getMessage());
        }
        return null;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == backButton) {
            this.dispose();
            if (previousWindow != null) {
                previousWindow.setVisible(true);
            }
        }
    }
}