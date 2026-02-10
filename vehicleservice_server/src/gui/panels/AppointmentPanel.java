package gui.panels;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JOptionPane;

import model.Appointment;
import model.Mail;
import model.ServiceHistoryItem;
import model.Status;
import model.User;
import rest.Client;
import util.InvoiceGenerator;

public class AppointmentPanel extends JPanel {

    private static final long serialVersionUID = 1L;
    private JLabel client;
    private JLabel date;
    private JLabel time;
    private JLabel type;
    private JTextField comm;
    private Appointment appointment;

    public AppointmentPanel(Appointment appointment) {
        this.appointment = appointment;
        
        setBackground(new Color(8, 100, 168));
        setForeground(new Color(204, 204, 204));
        setLayout(null);

        JLabel appLbl = new JLabel("TERMIN");
        appLbl.setFont(new Font("Constantia", Font.BOLD | Font.ITALIC, 16));
        appLbl.setBounds(10, 18, 140, 28);
        appLbl.setForeground(new Color(204, 204, 204));
        add(appLbl);

        JLabel clientLbl = new JLabel("~Klijent:");
        clientLbl.setFont(new Font("Constantia", Font.ITALIC, 14));
        clientLbl.setBounds(40, 56, 150, 28);
        clientLbl.setForeground(new Color(204, 204, 204));
        add(clientLbl);

        JLabel dateLbl = new JLabel("~Datum:");
        dateLbl.setFont(new Font("Constantia", Font.ITALIC, 14));
        dateLbl.setBounds(40, 88, 150, 28);
        dateLbl.setForeground(new Color(204, 204, 204));
        add(dateLbl);

        JLabel timeLbl = new JLabel("~Vrijeme:");
        timeLbl.setFont(new Font("Constantia", Font.ITALIC, 14));
        timeLbl.setBounds(40, 120, 150, 28);
        timeLbl.setForeground(new Color(204, 204, 204));
        add(timeLbl);

        JLabel typeLbl = new JLabel("~Vrsta usluge:");
        typeLbl.setFont(new Font("Constantia", Font.ITALIC, 14));
        typeLbl.setBounds(40, 152, 150, 28);
        typeLbl.setForeground(new Color(204, 204, 204));
        add(typeLbl);

        JLabel comLbl = new JLabel("~Komentar:");
        comLbl.setFont(new Font("Constantia", Font.ITALIC, 14));
        comLbl.setBounds(40, 184, 150, 28);
        comLbl.setForeground(new Color(204, 204, 204));
        add(comLbl);

        this.client = new JLabel(appointment.getFrom());
        client.setFont(new Font("Constantia", Font.ITALIC, 14));
        client.setBounds(223, 56, 188, 28);
        client.setForeground(new Color(204, 204, 204));
        add(client);

        this.date = new JLabel(appointment.getDate());
        date.setFont(new Font("Constantia", Font.ITALIC, 14));
        date.setBounds(223, 88, 188, 28);
        date.setForeground(new Color(204, 204, 204));
        add(date);

        this.time = new JLabel(appointment.getTime());
        time.setFont(new Font("Constantia", Font.ITALIC, 14));
        time.setBounds(223, 120, 188, 28);
        time.setForeground(new Color(204, 204, 204));
        add(time);

        this.type = new JLabel(appointment.getType().toString());
        type.setFont(new Font("Constantia", Font.ITALIC, 14));
        type.setBounds(223, 152, 188, 28);
        type.setForeground(new Color(204, 204, 204));
        add(type);

        this.comm = new JTextField("");
        comm.setFont(new Font("Constantia", Font.ITALIC, 14));
        comm.setBounds(223, 184, 188, 28);
        comm.setForeground(new Color(204, 204, 204));
        add(comm);

        JButton acceptBtn = new JButton("Prihvati");
        acceptBtn.addActionListener((ActionEvent e) -> {
            onAccept();
        });
        acceptBtn.setForeground(new Color(255, 255, 255));
        acceptBtn.setFont(new Font("Constantia", Font.BOLD, 10));
        acceptBtn.setBackground(new Color(74, 138, 186));
        acceptBtn.setBounds(421, 56, 103, 28);
        add(acceptBtn);

        JButton denyBtn = new JButton("Odbij");
        denyBtn.addActionListener((ActionEvent e) -> {
            onReject();
        });
        denyBtn.setForeground(new Color(255, 255, 255));
        denyBtn.setFont(new Font("Constantia", Font.BOLD, 10));
        denyBtn.setBackground(new Color(74, 138, 186));
        denyBtn.setBounds(421, 88, 103, 28);
        add(denyBtn);
    }

    private void onAccept() {
        String description = "Termin prihvaćen - " + comm.getText().trim();
        
        ServiceHistoryItem item = new ServiceHistoryItem(
            this.appointment,
            Status.COMPLETED,
            description
        );
        
        if (Client.sendHistoryItem(item)) {
            User user = getUserByUsername(this.appointment.getFrom());
            
            if (user != null) {
                byte[] invoiceZip = InvoiceGenerator.generateInvoiceZip(user, this.appointment, description);
                
                if (invoiceZip != null) {
                	String minimalBody = "";
                	
                    Mail mail = new Mail(
                        user.getEmail(),
                        "Faktura za servis vozila - " + this.appointment.getDate(),
                        "Poštovani/a " + user.getFirstName() + " " + user.getLastName() + ",\n\n" +
                        "U prilogu se nalazi faktura za izvršeni servis vašeg vozila.\n\n" +
                        "Datum servisa: " + this.appointment.getDate() + "\n" +
                        "Vrijeme: " + this.appointment.getTime() + "\n" +
                        "Vrsta usluge: " + this.appointment.getType().toString() + "\n\n" +
                        "Hvala vam što ste izabrali naš servis!\n\n" +
                        "S poštovanjem,\nVaš auto servis",
                        invoiceZip
                    );

                    
                    if (Client.sendMail(mail)) {
                        JOptionPane.showMessageDialog(this, 
                            "Termin je uspješno prihvaćen i faktura je poslata na email!", 
                            "Uspjeh", 
                            JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(this, 
                            "Termin je prihvaćen, ali greška pri slanju fakture!", 
                            "Djelomičan uspjeh", 
                            JOptionPane.WARNING_MESSAGE);
                    }
                } else {
                    JOptionPane.showMessageDialog(this, 
                        "Termin je prihvaćen, ali greška pri generiranju fakture!", 
                        "Djelomičan uspjeh", 
                        JOptionPane.WARNING_MESSAGE);
                }
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Termin je prihvaćen, ali korisnik nije pronađen!", 
                    "Djelomičan uspjeh", 
                    JOptionPane.WARNING_MESSAGE);
            }
            
            this.setVisible(false);
        } else {
            JOptionPane.showMessageDialog(this, "Greška pri prihvatanju termina!", "Greška", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void onReject() {
        String description = "Termin odbačen - " +  comm.getText().trim();
        
        ServiceHistoryItem item = new ServiceHistoryItem(
            this.appointment,
            Status.CANCELLED,
            description
        );
        
        if (Client.sendHistoryItem(item)) {
            JOptionPane.showMessageDialog(this, "Termin je uspješno odbačen!", "Uspjeh", JOptionPane.INFORMATION_MESSAGE);
            this.setVisible(false);
        } else {
            JOptionPane.showMessageDialog(this, "Greška pri odbacivanju termina!", "Greška", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private User getUserByUsername(String username) {
        List<User> allUsers = Client.getUsersFromServer();
        
        for (User user : allUsers) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }
        
        return null;
    }
}