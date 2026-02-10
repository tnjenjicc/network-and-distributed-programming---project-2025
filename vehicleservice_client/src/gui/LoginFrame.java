package gui;

import javax.swing.*;

import model.User;
import rest.Client;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginFrame extends JFrame {
	private static final long serialVersionUID = 1L;
	private JTextField usernameField;
    private JPasswordField passwordField;
    private Client client;

    public LoginFrame() {
    	client = new Client();
    	getContentPane().setFont(new Font("Constantia", Font.PLAIN, 10));
        setTitle("Client");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 450);
        setLocationRelativeTo(null);
        
        
        getContentPane().setBackground(new Color(74, 138, 186));
        getContentPane().setLayout(null);
        JLabel titleLabel = new JLabel("Klijent - PRIJAVA");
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

        JLabel passwordLabel = new JLabel("Lozinka:");
        passwordLabel.setFont(new Font("Constantia", Font.PLAIN, 10));
        passwordLabel.setForeground(new Color(204, 204, 204));
        passwordLabel.setBounds(50, 150, 134, 25);
        getContentPane().add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Constantia", Font.PLAIN, 10));
        passwordField.setBounds(223, 148, 150, 25);
        getContentPane().add(passwordField);

        JButton loginButton = new JButton("Prijava");
        loginButton.setFont(new Font("Constantia", Font.PLAIN, 15));
        loginButton.setForeground(new Color(255, 255, 255));
        loginButton.setBackground(new Color(8, 100, 168));
        loginButton.setBounds(50, 250, 124, 25);
        getContentPane().add(loginButton);
        
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	String username = usernameField.getText();
                String password = new String(passwordField.getPassword());

                if (username.isEmpty() || password.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Molimo unesite korisničko ime i lozinku.");
                    return;
                }

                User user = client.login(username, password);

                if (user != null) {
                	JOptionPane.showMessageDialog(null, "Prijava uspješna! Dobrodošli.");
                    new MainFrame(user).setVisible(true);
                    dispose();
                } else {
                	JOptionPane.showMessageDialog(null, "Prijava nije uspjela. Molimo pokušajte ponovo.");
                }
                
            }
        });
        
        JLabel registerLabel = new JLabel("Nemate nalog? Registracija.");
        registerLabel.setFont(new Font("Constantia", Font.PLAIN, 10));
        Color customColor = new Color(0, 255, 0); 
        registerLabel.setForeground(new Color(204, 204, 204));
        registerLabel.setBounds(50, 300, 200, 25);
        registerLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        getContentPane().add(registerLabel);
        

        registerLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
            		new RegistrationFrame().setVisible(true);
            		dispose();
            }
        });



       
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
