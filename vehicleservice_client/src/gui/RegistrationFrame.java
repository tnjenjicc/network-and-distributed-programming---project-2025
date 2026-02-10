package gui;

import model.User;
import model.Vehicle;
import rest.Client;

import javax.swing.*;
import java.awt.*;
import java.util.Date;

public class RegistrationFrame extends JFrame {

    private static final long serialVersionUID = 1L;
    private JTextField usernameField, firstNameField, lastNameField, addressField, phoneField, emailField;
    private JPasswordField passwordField, confirmPasswordField;
    private JTextField brandField, modelField, yearField, chassisField, registrationField, fuelTypeField, mileageField, lastServiceField;
    
    private Client client;

    public RegistrationFrame() {
        client = new Client();
        getContentPane().setFont(new Font("Constantia", Font.PLAIN, 10));
        setTitle("Client");
        setSize(600, 800); 
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(74, 138, 186));
        getContentPane().setLayout(null);

        JLabel titleLabel = new JLabel("Klijent - REGISTRACIJA");
        titleLabel.setForeground(new Color(204, 204, 204));
        titleLabel.setFont(new Font("Constantia", Font.BOLD, 20));
        titleLabel.setBounds(50, 30, 300, 30);
        getContentPane().add(titleLabel);
        
        JLabel usernameLabel = new JLabel("Korisničko ime:");
        usernameLabel.setFont(new Font("Constantia", Font.PLAIN, 10));
        usernameLabel.setForeground(Color.WHITE);
        usernameLabel.setBounds(50, 80, 120, 25);
        getContentPane().add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setFont(new Font("Constantia", Font.PLAIN, 10));
        usernameField.setBounds(180, 80, 200, 25);
        getContentPane().add(usernameField);

        JLabel passwordLabel = new JLabel("Lozinka:");
        passwordLabel.setFont(new Font("Constantia", Font.PLAIN, 10));
        passwordLabel.setForeground(Color.WHITE);
        passwordLabel.setBounds(50, 110, 120, 25);
        getContentPane().add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Constantia", Font.PLAIN, 10));
        passwordField.setBounds(180, 110, 200, 25);
        getContentPane().add(passwordField);

        JLabel confirmPasswordLabel = new JLabel("Potvrda lozinke:");
        confirmPasswordLabel.setFont(new Font("Constantia", Font.PLAIN, 10));
        confirmPasswordLabel.setForeground(Color.WHITE);
        confirmPasswordLabel.setBounds(50, 140, 120, 25);
        getContentPane().add(confirmPasswordLabel);

        confirmPasswordField = new JPasswordField();
        confirmPasswordField.setFont(new Font("Constantia", Font.PLAIN, 10));
        confirmPasswordField.setBounds(180, 140, 200, 25);
        getContentPane().add(confirmPasswordField);
        
        JLabel firstNameLabel = new JLabel("Ime:");
        firstNameLabel.setFont(new Font("Constantia", Font.PLAIN, 10));
        firstNameLabel.setForeground(Color.WHITE);
        firstNameLabel.setBounds(50, 170, 120, 25);
        getContentPane().add(firstNameLabel);

        firstNameField = new JTextField();
        firstNameField.setFont(new Font("Constantia", Font.PLAIN, 10));
        firstNameField.setBounds(180, 170, 200, 25);
        getContentPane().add(firstNameField);
        
        JLabel lastNameLabel = new JLabel("Prezime:");
        lastNameLabel.setFont(new Font("Constantia", Font.PLAIN, 10));
        lastNameLabel.setForeground(Color.WHITE);
        lastNameLabel.setBounds(50, 200, 120, 25);
        getContentPane().add(lastNameLabel);

        lastNameField = new JTextField();
        lastNameField.setFont(new Font("Constantia", Font.PLAIN, 10));
        lastNameField.setBounds(180, 200, 200, 25);
        getContentPane().add(lastNameField);
        
        JLabel addressLabel = new JLabel("Adresa:");
        addressLabel.setFont(new Font("Constantia", Font.PLAIN, 10));
        addressLabel.setForeground(Color.WHITE);
        addressLabel.setBounds(50, 230, 120, 25);
        getContentPane().add(addressLabel);

        addressField = new JTextField();
        addressField.setFont(new Font("Constantia", Font.PLAIN, 10));
        addressField.setBounds(180, 230, 200, 25);
        getContentPane().add(addressField);
        
        JLabel phoneLabel = new JLabel("Broj telefona:");
        phoneLabel.setFont(new Font("Constantia", Font.PLAIN, 10));
        phoneLabel.setForeground(Color.WHITE);
        phoneLabel.setBounds(50, 260, 120, 25);
        getContentPane().add(phoneLabel);

        phoneField = new JTextField();
        phoneField.setFont(new Font("Constantia", Font.PLAIN, 10));
        phoneField.setBounds(180, 260, 200, 25);
        getContentPane().add(phoneField);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Constantia", Font.PLAIN, 10));
        emailLabel.setForeground(Color.WHITE);
        emailLabel.setBounds(50, 290, 120, 25);
        getContentPane().add(emailLabel);

        emailField = new JTextField();
        emailField.setFont(new Font("Constantia", Font.PLAIN, 10));
        emailField.setBounds(180, 290, 200, 25);
        getContentPane().add(emailField);

        
        JLabel vehicleTitle = new JLabel("PODACI O VOZILU");
        vehicleTitle.setForeground(new Color(204, 204, 204));
        vehicleTitle.setFont(new Font("Constantia", Font.BOLD, 16));
        vehicleTitle.setBounds(50, 330, 300, 30);
        getContentPane().add(vehicleTitle);

        JLabel brandLabel = new JLabel("Marka:");
        brandLabel.setFont(new Font("Constantia", Font.PLAIN, 10));
        brandLabel.setForeground(Color.WHITE);
        brandLabel.setBounds(50, 370, 120, 25);
        getContentPane().add(brandLabel);

        brandField = new JTextField();
        brandField.setFont(new Font("Constantia", Font.PLAIN, 10));
        brandField.setBounds(180, 370, 200, 25);
        getContentPane().add(brandField);

        JLabel modelLabel = new JLabel("Model:");
        modelLabel.setFont(new Font("Constantia", Font.PLAIN, 10));
        modelLabel.setForeground(Color.WHITE);
        modelLabel.setBounds(50, 400, 120, 25);
        getContentPane().add(modelLabel);

        modelField = new JTextField();
        modelField.setFont(new Font("Constantia", Font.PLAIN, 10));
        modelField.setBounds(180, 400, 200, 25);
        getContentPane().add(modelField);

        JLabel yearLabel = new JLabel("Godina proizvodnje:");
        yearLabel.setFont(new Font("Constantia", Font.PLAIN, 10));
        yearLabel.setForeground(Color.WHITE);
        yearLabel.setBounds(50, 430, 120, 25);
        getContentPane().add(yearLabel);

        yearField = new JTextField();
        yearField.setFont(new Font("Constantia", Font.PLAIN, 10));
        yearField.setBounds(180, 430, 200, 25);
        getContentPane().add(yearField);

        JLabel chassisLabel = new JLabel("Broj šasije:");
        chassisLabel.setFont(new Font("Constantia", Font.PLAIN, 10));
        chassisLabel.setForeground(Color.WHITE);
        chassisLabel.setBounds(50, 460, 120, 25);
        getContentPane().add(chassisLabel);

        chassisField = new JTextField();
        chassisField.setFont(new Font("Constantia", Font.PLAIN, 10));
        chassisField.setBounds(180, 460, 200, 25);
        getContentPane().add(chassisField);

        JLabel registrationLabel = new JLabel("Registarski broj:");
        registrationLabel.setFont(new Font("Constantia", Font.PLAIN, 10));
        registrationLabel.setForeground(Color.WHITE);
        registrationLabel.setBounds(50, 490, 120, 25);
        getContentPane().add(registrationLabel);

        registrationField = new JTextField();
        registrationField.setFont(new Font("Constantia", Font.PLAIN, 10));
        registrationField.setBounds(180, 490, 200, 25);
        getContentPane().add(registrationField);

        JLabel fuelTypeLabel = new JLabel("Vrsta goriva:");
        fuelTypeLabel.setFont(new Font("Constantia", Font.PLAIN, 10));
        fuelTypeLabel.setForeground(Color.WHITE);
        fuelTypeLabel.setBounds(50, 520, 120, 25);
        getContentPane().add(fuelTypeLabel);

        fuelTypeField = new JTextField();
        fuelTypeField.setFont(new Font("Constantia", Font.PLAIN, 10));
        fuelTypeField.setBounds(180, 520, 200, 25);
        getContentPane().add(fuelTypeField);

        JLabel mileageLabel = new JLabel("Kilometraža:");
        mileageLabel.setFont(new Font("Constantia", Font.PLAIN, 10));
        mileageLabel.setForeground(Color.WHITE);
        mileageLabel.setBounds(50, 550, 120, 25);
        getContentPane().add(mileageLabel);

        mileageField = new JTextField();
        mileageField.setFont(new Font("Constantia", Font.PLAIN, 10));
        mileageField.setBounds(180, 550, 200, 25);
        getContentPane().add(mileageField);
        
        JLabel lastServiceLabel = new JLabel("Poslednji servis (dd.mm.yyyy):");
        lastServiceLabel.setFont(new Font("Constantia", Font.PLAIN, 10));
        lastServiceLabel.setForeground(Color.WHITE);
        lastServiceLabel.setBounds(50, 580, 160, 25);
        getContentPane().add(lastServiceLabel);

        lastServiceField = new JTextField();
        lastServiceField.setFont(new Font("Constantia", Font.PLAIN, 10));
        lastServiceField.setBounds(220, 580, 160, 25);
        getContentPane().add(lastServiceField);


        JButton registerButton = new JButton("Registracija");
        registerButton.setFont(new Font("Constantia", Font.PLAIN, 15));
        registerButton.setForeground(new Color(255, 255, 255));
        registerButton.setBackground(new Color(8, 100, 168));
        registerButton.setBounds(50, 630, 120, 25);
        getContentPane().add(registerButton);
        

        registerButton.addActionListener(e -> handleRegistration());
    }

    private void handleRegistration() {
        String username = usernameField.getText();
        String firstName = firstNameField.getText();
        String lastName = lastNameField.getText();
        String address = addressField.getText();
        String phoneNumber = phoneField.getText();
        String email = emailField.getText();
        String password = new String(passwordField.getPassword());
        String confirmPassword = new String(confirmPasswordField.getPassword());
        
        
        String brand = brandField.getText();
        String model = modelField.getText();
        String yearText = yearField.getText();
        String chassisNumber = chassisField.getText();
        String registrationNumber = registrationField.getText();
        String fuelType = fuelTypeField.getText();
        String mileageText = mileageField.getText();
        String lastServiceText = lastServiceField.getText();
        

        if (username.isEmpty() || firstName.isEmpty() || lastName.isEmpty() || 
                address.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty() ||
                brand.isEmpty() || model.isEmpty() || yearText.isEmpty() || chassisNumber.isEmpty() ||
                registrationNumber.isEmpty() || fuelType.isEmpty() || mileageText.isEmpty() || lastServiceText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Sva polja moraju biti popunjena!", "Greška", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, "Lozinke se ne poklapaju!", "Greška", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            int year = Integer.parseInt(yearText);
            int mileage = Integer.parseInt(mileageText);


            Vehicle vehicle = new Vehicle(brand, model, year, chassisNumber, registrationNumber, 
                                        fuelType, mileage, lastServiceText); 
            
            User user = new User(username, password, firstName, lastName, address, phoneNumber, email, vehicle);

            boolean success = client.addRequestOnServer(user);

            if (success) {
                JOptionPane.showMessageDialog(this, "Registracija će biti obrađena. Molimo pričekajte.");
                LoginFrame loginFrame = new LoginFrame();
                loginFrame.setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Registracija neuspješna. Pokušajte ponovo.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Godina proizvodnje i kilometraža moraju biti brojevi!", "Greška", JOptionPane.ERROR_MESSAGE);
        }
    }
}