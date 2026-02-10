package gui.panels;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

import gui.MainFrame;
import model.Appointment;
import model.ServiceType;
import rest.Client;

public class MakeAppointmentPanel extends JPanel {
	private static final long serialVersionUID = 1L;
	private JTextField dateField;
    private JTextField timeField;
    private JComboBox<String> serviceTypeComboBox;
    private MainFrame parentFrame;
    
    public MakeAppointmentPanel(MainFrame parentFrame) {
    	this.parentFrame = parentFrame;
        
		setBackground(new Color(74, 138, 186));
		setForeground(new Color(0, 0,0));
        setLayout(null);
        
        JLabel dateLabel = new JLabel("Datum:");
        dateLabel.setFont(new Font("Constantia", Font.PLAIN, 14));
        dateLabel.setForeground(new Color(204, 204, 204));
        dateLabel.setBounds(40, 56, 106, 28);
        add(dateLabel);

        dateField = new JTextField();
        dateField.setFont(new Font("Constantia", Font.PLAIN, 14));
        dateField.setBounds(156, 56, 174, 25);
        add(dateField);

        JLabel timeLabel = new JLabel("Vrijeme:");
        timeLabel.setFont(new Font("Constantia", Font.PLAIN, 14));
        timeLabel.setForeground(new Color(204, 204, 204));
        timeLabel.setBounds(40, 88, 106, 28);
        add(timeLabel);

        timeField = new JTextField();
        timeField.setBounds(156, 88, 174, 25);
        timeField.setFont(new Font("Constantia", Font.PLAIN, 14));
        add(timeField);
        
        JLabel serviceTypeLabel = new JLabel("Vrsta usluge:");
        serviceTypeLabel.setFont(new Font("Constantia", Font.PLAIN, 14));
        serviceTypeLabel.setForeground(new Color(204, 204, 204));
        serviceTypeLabel.setBounds(40, 120, 106, 28);
        add(serviceTypeLabel);

        String[] serviceTypes = {"Redovni servis", "Popravka"};
        serviceTypeComboBox = new JComboBox<>(serviceTypes);
        serviceTypeComboBox.setBounds(156, 120, 174, 25);
        add(serviceTypeComboBox);

        JButton sendButton = new JButton("Zakaži termin");
        sendButton.setFont(new Font("Constantia", Font.PLAIN, 15));
        sendButton.setForeground(new Color(255, 255, 255));
        sendButton.setBackground(new Color(8, 100, 168));
        sendButton.setBounds(156, 155, 174, 25);
        add(sendButton);
        

        sendButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                scheduleAppointment();
            }
        });
    }
    
    private void scheduleAppointment() {
        String dateString = dateField.getText();
        String timeString = timeField.getText();
        String serviceTypeString = (String) serviceTypeComboBox.getSelectedItem();


        ServiceType serviceType = serviceTypeString.equals("Redovni servis") ? 
            ServiceType.REGULAR_SERVICE : ServiceType.REPAIR;

        Appointment appointment = new Appointment(parentFrame.getCurrentUser().getUsername(), dateString, timeString, serviceType);

        if (Client.addAppointment(appointment, parentFrame.getCurrentUser().getUsername())) {
            JOptionPane.showMessageDialog(this, "Termin je uspješno zakazan!", "Uspjeh", JOptionPane.INFORMATION_MESSAGE);
            
            MainFrame.addLocalAppointment(appointment);
            
            dateField.setText("");
            timeField.setText("");
            serviceTypeComboBox.setSelectedIndex(0);
            
            AppointmentsPanel refreshedPanel = new AppointmentsPanel(parentFrame);
            JScrollPane scrollPane = new JScrollPane(refreshedPanel);
            parentFrame.mainPanel.add(scrollPane, "appointmentsPanel");
            parentFrame.cardLayout.show(parentFrame.mainPanel, "appointmentsPanel");
            parentFrame.mainPanel.revalidate();
            parentFrame.mainPanel.repaint();
        } else {
            JOptionPane.showMessageDialog(this, "Greška pri zakazivanju termina!", "Greška", JOptionPane.ERROR_MESSAGE);
        }
    }
}
