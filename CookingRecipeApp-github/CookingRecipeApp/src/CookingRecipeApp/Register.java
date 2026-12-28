package CookingRecipeApp;

import java.awt.*;
import java.awt.event.*;

import javax.swing.*;

public class Register extends JFrame implements ActionListener{
	
	JButton Register,Login;
	JTextField tfusername,tfName ;
	JPasswordField tfpassword;
	
	Register() {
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
        
        JLabel Msg = new JLabel("Create Account");
        Msg.setFont(new Font("Inter",Font.BOLD, 30));
        p2.add(Msg);
        Msg.setBounds(105,55,500,90);
        Msg.setForeground(Color.decode("#525252")); // Font color
        
        JLabel email = new JLabel("Email:");
        email.setFont(new Font("Inter",Font.PLAIN, 18));
        p2.add(email);
        email.setBounds(105,115,200,40);
        email.setForeground(Color.decode("#525252")); // Font color
		
        
        tfusername = new JTextField();
        tfusername.setBounds(105,150,300,30);
        tfusername.setBorder(BorderFactory.createCompoundBorder(
        		tfusername.getBorder(),
        	    BorderFactory.createEmptyBorder(5, 5, 5, 5)
        	));
        
        p2.add(tfusername);
        
        JLabel Name = new JLabel("Full Name:");
        Name.setFont(new Font("Inter",Font.PLAIN, 18));
        p2.add(Name);
        Name.setBounds(105,180,200,40);
        Name.setForeground(Color.decode("#525252")); // Font color
		
        
        tfName = new JTextField();
        tfName.setBorder(BorderFactory.createCompoundBorder(
        		tfName.getBorder(),
        	    BorderFactory.createEmptyBorder(5, 5, 5, 5) // for padding inside text Field
        	));
        tfName.setBounds(105,215,300,30);
        
        p2.add(tfName);
        
        JLabel password = new JLabel("Password:");
        password.setFont(new Font("Inter",Font.PLAIN, 18));
        p2.add(password);
        password.setBounds(105,245,200,40);
        password.setForeground(Color.decode("#525252")); // Font color
		
        
        tfpassword = new JPasswordField();
        tfpassword.setBorder(BorderFactory.createCompoundBorder(
        		tfpassword.getBorder(),
        	    BorderFactory.createEmptyBorder(5, 5, 5, 5)
        	));
        tfpassword.setBounds(105,280,300,30);
        
        p2.add(tfpassword);
        
        Register = new JButton("Register");
        Register.setBounds(105,325,300,30);
        Register.setBackground(Color.decode("#AF6553"));
        Register.setForeground(Color.WHITE);
        Register.setFont(new Font("Inter",Font.BOLD, 18));
        Register.setBorder(BorderFactory.createEmptyBorder());
        Register.addActionListener(this);
        p2.add(Register);
        
        JLabel sign = new JLabel("Already have an account?");
        sign.setFont(new Font("Inter",Font.PLAIN, 12));
        p2.add(sign);
        sign.setBounds(105,350,160,40);
        sign.setForeground(Color.decode("#A9A9A9")); // Font color
        
        
        Login = new JButton("Login");
        Login.setBounds(235,355,50,30);
        Login.setBackground(Color.WHITE);
        Login.setForeground(Color.decode("#AF6553"));
        Login.setBorder(BorderFactory.createEmptyBorder());
        Login.addActionListener(this);
        p2.add(Login);
		setVisible(true);
	}
	public void actionPerformed(ActionEvent ae) {
		if(ae.getSource()== Login) {
			dispose();
			new Login();
		}
		else if (ae.getSource()== Register) {
			
			String email = tfusername.getText();
			String password = tfpassword.getText();
			String name = tfName.getText();
			if(email.contains("@")) {
				if(password.length()>=8) {
					String[] keyword={"!","@","#","$","%","^","&","*"};
					String[] keyword1={"1","2","0","3","4","5","6","7","8","9",};
					String[] keyword2={"A","B","C","D","E","F","G","H","I","J","K","L","M","N","O","P","Q","R","S","T","U","V","W","X","Y","Z"};
					boolean temp= false,temp2= false,temp1 = false;
					for (String i : keyword) {
						if (password.contains(i)){
							temp =true;
							break;
						}
					}
					for (String i : keyword1) {
						if (password.contains(i)){
							temp1 =true;
							break;
						}
					}
					for (String i : keyword2) {
						if (password.contains(i)){
							temp2 =true;
							break;
						}
					}
					if(temp && temp1 && temp2) {
							String query ="insert into account values('"+email+"','"+name+"','"+password+"');";
							
							
							try {
								Conn c = new Conn();
								c.s.executeUpdate(query);
								
								
								
								JOptionPane.showMessageDialog(null, "Account created succesfully ");
								dispose();
								new Login();
				
							}
							catch(Exception e) {
								e.printStackTrace();
							}
							
					}
					else {
						JOptionPane.showMessageDialog(null, "ENTER VALID PASSWORD");
					}
				}
				else {
					JOptionPane.showMessageDialog(null, "ENTER VALID PASSWORD");
				}
			}
			else {
				JOptionPane.showMessageDialog(null, "ENTER VALID EMAIL");
			}
		}
	}
	public static void main(String[] args) {
		new Register(); //Anonymous object
	}
}