package CookingRecipeApp;

import java.awt.*;
import javax.swing.*;
import java.sql.*;
import java.io.*;
import java.nio.file.*;

public class Splash {
    private static final String DB_NAME = "chefitup";
    private static final String SQL_FILE = "/output.sql"; 
    private static final String MYSQL_PATH = "C:\\Program Files\\MySQL\\MySQL Server 8.0\\bin\\mysql.exe"; // CHANGE THE PATH TO YOUR mysql.exe file (IF THE FILE PATH IS DIFFERENT).
    private static final String USER = "root";
    private static final String PASS = "YOUR_PASSWORD";

    public static void main(String[] args) {
        SplashFrame f1 = new SplashFrame();
        f1.setVisible(true);
        f1.getContentPane().setBackground(Color.WHITE);
        f1.setSize(800, 500);
        f1.setLocation(350, 140);
        f1.setLayout(null);

        new Thread(() -> initializeDatabase()).start();
    }

    private static void initializeDatabase() {
        try {
            Connection rootConn = DriverManager.getConnection("jdbc:mysql://localhost:3306/", USER, PASS);
            Statement stmt = rootConn.createStatement();
            
            ResultSet rs = stmt.executeQuery("SHOW DATABASES LIKE '" + DB_NAME + "'");
            if (!rs.next()) {
                System.out.println("Creating and importing " + DB_NAME + " database...");
                stmt.executeUpdate("CREATE DATABASE " + DB_NAME);
                
                // Copy SQL file to temperory location
                File tempSqlFile = copyResourceToTempFile();
                importUsingMySQLCommand(tempSqlFile);
                tempSqlFile.delete();
                
                System.out.println("Database imported successfully");
            }
            
            rs.close();
            stmt.close();
            rootConn.close();
            
            new Conn();
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, 
                "Database initialization failed:\n" + e.getMessage(), 
                "Database Error", 
                JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }
    }

    private static File copyResourceToTempFile() throws IOException {
        InputStream in = Splash.class.getResourceAsStream(SQL_FILE);
        if (in == null) {
            throw new FileNotFoundException("SQL file not found in resources: " + SQL_FILE);
        }
        
        File tempFile = File.createTempFile("dbimport", ".sql");
        tempFile.deleteOnExit();
        
        // Copying output.sql
        Files.copy(in, tempFile.toPath(), StandardCopyOption.REPLACE_EXISTING);
        in.close();
        
        return tempFile;
    }

    private static void importUsingMySQLCommand(File sqlFile) throws IOException, InterruptedException {
        ProcessBuilder pb = new ProcessBuilder(
            MYSQL_PATH,
            "-u" + USER,
            "-p" + PASS,
            DB_NAME,
            "-e",
            "source " + sqlFile.getAbsolutePath().replace("\\", "/") // Fix path separators
        );
        
        pb.redirectErrorStream(true);
        Process process = pb.start();
        
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println("MySQL: " + line);
            }
        }
        
        int exitCode = process.waitFor();
        if (exitCode != 0) {
            throw new IOException("MySQL import failed with exit code " + exitCode);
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