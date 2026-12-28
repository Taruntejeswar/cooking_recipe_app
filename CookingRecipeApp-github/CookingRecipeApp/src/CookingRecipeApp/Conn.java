package CookingRecipeApp;

import java.sql.*;

public class Conn {
	Connection c;
	Statement s;
	
	Conn() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			c = DriverManager.getConnection("jdbc:mysql://localhost:3306/ChefItUp","root","YOUR_PASSWORD"); // CHANGE root to your mysql username (if it is different). and YOUR_PASSWORD to your mysql password.
			s = c.createStatement();
		} catch(Exception e) {
			e.printStackTrace();
		}
		}
}
