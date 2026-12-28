package CookingRecipeApp;

import java.awt.*;
import javax.swing.*;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.sql.*;

public class Splash {

    public static void main(String[] args) {
        SplashFrame f1 = new SplashFrame();
        f1.setVisible(true);
        f1.getContentPane().setBackground(Color.WHITE);
        f1.setSize(800, 500);
        f1.setLocation(350, 140);
        f1.setLayout(null);

        new Thread(() -> initializeDatabase()).start();
    }

    // Creates and fills the database on the first run. Needs no mysql.exe path.
    static void initializeDatabase() {
        try (Connection root = DriverManager.getConnection(Conn.SERVER + "?allowMultiQueries=true", Conn.USER, Conn.PASS);
             Statement stmt = root.createStatement()) {
            boolean ready;
            try (ResultSet rs = stmt.executeQuery("SELECT 1 FROM information_schema.tables WHERE table_schema = '"
                    + Conn.DB_NAME + "' AND table_name = 'recipes'")) {
                ready = rs.next();
            }
            if (!ready) {
                stmt.execute("CREATE DATABASE IF NOT EXISTS " + Conn.DB_NAME);
                stmt.execute("USE " + Conn.DB_NAME);
                try (InputStream in = Splash.class.getResourceAsStream("/Output.sql")) {
                    if (in == null) {
                        throw new FileNotFoundException("SQL file not found in resources: /Output.sql");
                    }
                    stmt.execute(new String(in.readAllBytes(), StandardCharsets.UTF_8));
                    // Walk through every statement's result so that errors are not silently skipped
                    while (stmt.getMoreResults() || stmt.getUpdateCount() != -1) { }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database initialization failed:\n" + e.getMessage(),
                "Database Error", JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }
    }
}

class SplashFrame extends JFrame implements Runnable{
    Thread t1;
    SplashFrame(){
        GridBagConstraints gbc = new GridBagConstraints();
        GridBagLayout layout = new GridBagLayout();
        this.setLayout(layout);
        
        gbc.gridx = 0;
        gbc.gridy = 0;
        ImageIcon c1 = new ImageIcon(ClassLoader.getSystemResource("Splash.gif"));
        Image i1 = c1.getImage().getScaledInstance(560, 420,Image.SCALE_DEFAULT);
        ImageIcon i2 = new ImageIcon(i1);
        
        JLabel l1 = new JLabel(i2);
        this.add(l1,gbc);
        setSize(780, 400);
        setPreferredSize(getSize());
        
//        gbc.gridx = 0;
//        gbc.gridy = 1;
//        
//        
//        JLabel sign = new JLabel("CHEF IT UP!");
//        sign.setFont(new Font("Inter",Font.BOLD, 30));
//        add(sign,gbc);
//        sign.setForeground(Color.decode("#A9A9A9")); // Font color
       
        setUndecorated(true);
        t1 = new Thread(this);
        t1.start();
    }
    public void run(){
        try{
            Thread.sleep(7000);
            this.dispose();
            new Login();

        }catch(Exception e){
            e.printStackTrace();
        }
    }
}