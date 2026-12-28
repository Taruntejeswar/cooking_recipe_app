package CookingRecipeApp;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class MultiIngredientSearchWindow extends JFrame implements ActionListener {

    private JComboBox<String> ingredientComboBox;
    private JButton addButton, searchButton, removeButton;
    private DefaultListModel<String> ingredientListModel;
    private JList<String> ingredientList;
    private String[] allIngredients ;
    
    public MultiIngredientSearchWindow() {
        setTitle("Recipe Ingredient Search");
        setBounds(500, 300, 600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);
        setLocation(470,190);
        setResizable(false);
        setVisible(true);
        
        JLabel label = new JLabel("Enter one ingredient at a time:");
        label.setBounds(50, 30, 400, 25);
        label.setFont(new Font("Tahoma", Font.PLAIN, 14));
        add(label);

        ingredientComboBox = new JComboBox<>();
        ingredientComboBox.setEditable(true);
        ingredientComboBox.setBounds(50, 60, 300, 30);
        ingredientComboBox.setFont(new Font("Tahoma", Font.PLAIN, 14));
        add(ingredientComboBox);
        
        removeButton = new JButton("Remove Ingredient");
        removeButton.setBounds(200, 320, 180, 30); // Positioned below search button
        removeButton.setBackground(Color.decode("#C2624A"));
        removeButton.setForeground(Color.WHITE);
        removeButton.addActionListener(this);
        add(removeButton);

        // Add ingredients manually
        allIngredients = new String[] {
        		"bread", "avocado", "lemon juice", "salt", "pepper", "red pepper flakes",
                "Greek yogurt", "granola", "honey", "mixed berries", "tortilla", "eggs",
                "cheese", "black beans", "salsa", "oats", "milk", "banana", "cinnamon",
                "vanilla", "butter", "spinach", "yogurt", "almond milk", "peanut butter",
                "bell peppers", "onion", "chia seeds", "english muffin", "ham", "tomatoes",
                "mozzarella", "basil", "olive oil", "balsamic", "romaine", "caesar dressing",
                "parmesan", "tuna", "mayo", "celery", "carrots", "potatoes", "broth",
                "bacon", "lettuce", "quinoa", "cucumber", "feta", "olives", "ground beef",
                "tomato sauce", "garlic", "pasta", "cherry tomatoes", "italian dressing",
                "ranch", "cream", "chips", "hummus", "sour cream", "chives", "noodles",
                "spaghetti", "beef strips", "broccoli", "soy sauce", "rice", "salmon",
                "dill", "breadcrumbs", "pork chops", "apple sauce", "mustard", "shrimp",
                "ketchup", "nuts", "dried fruit", "chocolate chips", "coffee", "ice",
                "sugar", "flour", "chocolate", "cream cheese", "ladyfingers", "cocoa",
                "graham crackers", "matcha", "orange juice", "tea", "cardamom", "ginger",
                "cloves", "simple syrup", "arborio rice", "white wine", "lamb", "coconut milk",
                "curry paste", "eggplant", "teriyaki sauce", "sesame seeds", "dates", "oats",
                "peanut butter", "cayenne", "brown sugar", "jalapeno", "mascarpone", "lemons",
                "apples", "falafel", "tahini", "mint", "cilantro", "chili", "ramen noodles",
                "miso paste", "bamboo shoots", "green onions", "pork", "lentils", "red onion"
        };

        for (String item : allIngredients) {
            ingredientComboBox.addItem(item);
        }

        // auto-suggest while Typing
        JTextField editor = (JTextField) ingredientComboBox.getEditor().getEditorComponent();
        editor.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                String input = editor.getText().toLowerCase();
                ingredientComboBox.hidePopup();
                ingredientComboBox.removeAllItems();
                for (String item : allIngredients) {
                    if (item.toLowerCase().contains(input)) {
                        ingredientComboBox.addItem(item);
                    }
                }
                editor.setText(input);
                ingredientComboBox.setPopupVisible(true);
            }
        });

        addButton = new JButton("Add Ingredient");
        addButton.setBounds(370, 60, 150, 30);
        addButton.setBackground(Color.DARK_GRAY);
        addButton.setForeground(Color.WHITE);
        addButton.addActionListener(this);
        add(addButton);

        ingredientListModel = new DefaultListModel<>();
        ingredientList = new JList<>(ingredientListModel);
        JScrollPane scrollPane = new JScrollPane(ingredientList);
        scrollPane.setBounds(50, 110, 470, 150);
        add(scrollPane);

        searchButton = new JButton("Search Recipes");
        searchButton.setBounds(200, 280, 180, 30);
        searchButton.setBackground(Color.BLACK);
        searchButton.setForeground(Color.WHITE);
        searchButton.addActionListener(this);
        add(searchButton);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton) {
            String input = ((String) ingredientComboBox.getSelectedItem()).trim().toLowerCase();
            
            // Check if the input exactly matches any item in allIngredients
            boolean isValid = false;
            for (String item : allIngredients) {
                if (item.equalsIgnoreCase(input)) {
                    isValid = true;
                    break;
                }
            }
            
            if (isValid && !ingredientListModel.contains(input)) {
                ingredientListModel.addElement(input);
                ((JTextField)ingredientComboBox.getEditor().getEditorComponent()).setText("");
            } else if (!isValid) {
                JOptionPane.showMessageDialog(this, "Please select a valid ingredient from the list");
            }
        

        } else if (e.getSource() == searchButton) {
            if (ingredientListModel.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please add ingredients to search.");
            } else {
                ArrayList<String> ingredients = new ArrayList<>();
                for (int i = 0; i < ingredientListModel.size(); i++) {
                    ingredients.add(ingredientListModel.get(i));
                }

                 
                RecipeDisplayWindow displayWindow = new RecipeDisplayWindow(ingredients, this , allIngredients);
                displayWindow.setVisible(true);
                this.setVisible(false);
                
                // You could replace this with your recipe search logic
            }
        }
        else if (e.getSource() == removeButton) {
            int selectedIndex = ingredientList.getSelectedIndex();
            if (selectedIndex != -1) {
                ingredientListModel.remove(selectedIndex); // Remove selected item
            } else {
                JOptionPane.showMessageDialog(this, "Please select an ingredient to remove.");
            }
        }
    }

    public static void main(String[] args) {
        new MultiIngredientSearchWindow().setVisible(true);
    }
}