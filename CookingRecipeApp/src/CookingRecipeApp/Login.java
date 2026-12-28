package CookingRecipeApp;

import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.*;

public class Login extends JFrame implements ActionListener{
	
	JButton Register ,login;
	JTextField tfusername;
	JPasswordField tfpassword;
	Login() {
		setSize(960,540);
		setLocation(295,140);
		setResizable(false);
		
		setLayout(null);
		
		
		
		ImageIcon c1 = new ImageIcon(ClassLoader.getSystemResource("Login_BG.jpg")); // Background img
		Image i1 = c1.getImage().getScaledInstance(960, 540,Image.SCALE_DEFAULT);
		ImageIcon i2 = new ImageIcon(i1);
        JLabel l1 = new JLabel(i2);
        l1.setBounds(0,0,960,540);
        this.add(l1);
        setContentPane(l1); // to send image to the back since JLabel doesn't have a layout manager set by default
        
        
        JPanel p2 = new JPanel();
		p2.setBackground(Color.WHITE);
		p2.setBounds(419,0,541,540);
		add(p2);
		p2.setLayout(null);
        
        JLabel Msg = new JLabel("Welcome Back!");
        Msg.setFont(new Font("Inter",Font.BOLD, 30));
        p2.add(Msg);
        Msg.setBounds(105,90,500,90);
        Msg.setForeground(Color.decode("#525252")); // Font color
        
        JLabel email = new JLabel("Email:");
        email.setFont(new Font("Inter",Font.PLAIN, 18));
        p2.add(email);
        email.setBounds(105,150,200,40);
        email.setForeground(Color.decode("#525252")); // Font color
		
        
        tfusername = new JTextField();
        tfusername.setBounds(105,185,300,30);
        tfusername.setBorder(BorderFactory.createCompoundBorder(
        		tfusername.getBorder(),
        	    BorderFactory.createEmptyBorder(5, 5, 5, 5)
        	));
        
        p2.add(tfusername);
        
        
        JLabel password = new JLabel("Password:");
        password.setFont(new Font("Inter",Font.PLAIN, 18));
        p2.add(password);
        password.setBounds(105,215,200,40);
        password.setForeground(Color.decode("#525252")); // Font color
		
        
        tfpassword = new JPasswordField();
        tfpassword.setBorder(BorderFactory.createCompoundBorder(
        		tfpassword.getBorder(),
        	    BorderFactory.createEmptyBorder(5, 5, 5, 5)
        	));
        tfpassword.setBounds(105,250,300,30);
        
        p2.add(tfpassword);
        
        login = new JButton("Login");
        login.setBounds(105,300,300,30);
        login.setBackground(Color.decode("#AF6553"));
        login.setForeground(Color.WHITE);
        login.setFont(new Font("Inter",Font.BOLD, 18));
        login.setBorder(BorderFactory.createEmptyBorder());
        login.addActionListener(this);
        p2.add(login);
        
        JLabel sign = new JLabel("Create an account?");
        sign.setFont(new Font("Inter",Font.PLAIN, 12));
        p2.add(sign);
        sign.setBounds(105,330,130,40);
        sign.setForeground(Color.decode("#A9A9A9")); // Font color
        
        
        Register = new JButton("Register");
        Register.setBounds(210,335,50,30);
        Register.setBackground(Color.WHITE);
        Register.setForeground(Color.decode("#AF6553"));
        Register.setBorder(BorderFactory.createEmptyBorder());
        Register.addActionListener(this);
        
        p2.add(Register);
		setVisible(true);
	}
	public void actionPerformed(ActionEvent ae) {
		if(ae.getSource()== Register ) {
			dispose();
			new Register();
		}
		else if (ae.getSource()== login ) {
			String email = tfusername.getText();
			String password = tfpassword.getText();
			
			try {
				Conn con = new Conn();
                String sql = "select * from account where email=? and password=?";
                PreparedStatement st = con.c.prepareStatement(sql);

                st.setString(1, email);
                st.setString(2, password);

                ResultSet rs = st.executeQuery();
                if (rs.next()) {
                    this.dispose();
                    new MultiIngredientSearchWindow().setVisible(true);
                } 
                else {
		JOptionPane.showMessageDialog(null, "Invalid Login or Password!");
                }
			}
			catch(Exception e) {
				e.printStackTrace();
			}
		}
	}
	
	public static void main(String[] args) {
		new Login(); //Anonymous object
	}
}