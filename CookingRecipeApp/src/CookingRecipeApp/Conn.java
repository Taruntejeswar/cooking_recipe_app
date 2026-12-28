package CookingRecipeApp;

import java.sql.*;

public class Conn {
	// CHANGE these to your MySQL username and password. This is the only place you need to edit.
	static final String USER = "root";
	static final String PASS = "YOUR_PASSWORD";
	static final String SERVER = "jdbc:mysql://localhost:3306/";
	static final String DB_NAME = "chefitup";

	public Connection c;
	public Statement s;

	public Conn() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			c = DriverManager.getConnection(SERVER + DB_NAME, USER, PASS);
			s = c.createStatement();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
