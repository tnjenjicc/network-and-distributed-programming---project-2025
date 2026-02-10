package gui;

import javax.swing.*;

import client.Client;
import util.LoggerConfig;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.logging.Level;
import java.util.logging.Logger;


public class LoginFrame extends JFrame {
	private static final long serialVersionUID = 1L;
	
    private JTextField usernameField;
    private Client client;
    
    private static final Logger logger = LoggerConfig.getLogger(LoginFrame.class);
	

    public LoginFrame() {
    	getContentPane().setFont(new Font("Constantia", Font.PLAIN, 10));  
        setTitle("Supplier");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 450);
        setLocationRelativeTo(null);
        
        
        getContentPane().setBackground(new Color(74, 138, 186));
        getContentPane().setLayout(null);
        JLabel titleLabel = new JLabel("Dobavljač - PRIJAVA");
        titleLabel.setBackground(new Color(204, 204, 204));
        titleLabel.setForeground(new Color(204, 204, 204));
        titleLabel.setFont(new Font("Constantia", Font.BOLD, 20));
        titleLabel.setBounds(50, 30, 300, 30);
        getContentPane().add(titleLabel);

        
        JLabel usernameLabel = new JLabel("Korisničko ime:");
        usernameLabel.setFont(new Font("Constantia", Font.PLAIN, 10));
        usernameLabel.setForeground(new Color(204, 204, 204));
        usernameLabel.setBounds(50, 98, 134, 27);
        getContentPane().add(usernameLabel);
        
        usernameField = new JTextField();
        usernameField.setFont(new Font("Constantia", Font.PLAIN, 10));
        usernameField.setBounds(223, 97, 150, 25);
        getContentPane().add(usernameField);


        JButton loginButton = new JButton("Prijava");
        loginButton.setFont(new Font("Constantia", Font.PLAIN, 15));
        loginButton.setForeground(new Color(255, 255, 255));
        loginButton.setBackground(new Color(8, 100, 168));
        loginButton.setBounds(50, 250, 124, 25);
        getContentPane().add(loginButton);
        
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performLogin();
                dispose();
            }
        });

        

    }
    
    public void performLogin() {
        try {
            String username = usernameField.getText();
            client=new Client(username);
            String response = client.login(username);

            if ("OK".equals(response)) {
            	new PartsFrame(client).setVisible(true);
            	this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Neuspješna prijava", "Greška", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
        	logger.log(Level.WARNING,e.fillInStackTrace().toString());
        }
    }




    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                    new LoginFrame().setVisible(true);
            }
        });
    }
}
