package gui.panels;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import gui.MainFrame;
import model.Appointment;

public class AppointmentsPanel extends JPanel {

    private static final long serialVersionUID = 1L;
    private int appointmentCount = 0;
    private MainFrame mf;

    public AppointmentsPanel(MainFrame parentFrame) {
        this.mf = parentFrame;

		setBackground(new Color(74, 138, 186));
        setForeground(new Color(0, 0, 0));
        setLayout(null);

        JButton addAppButton = new JButton("Dodaj termin");
        addAppButton.setFont(new Font("Constantia", Font.PLAIN, 15));
        addAppButton.setForeground(new Color(255, 255, 255));
        addAppButton.setBackground(new Color(8, 100, 168));
        addAppButton.setBounds(450, 115, 150, 25);
        add(addAppButton);

        addAppButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                MakeAppointmentPanel map = new MakeAppointmentPanel(parentFrame);
                JScrollPane scrol = new JScrollPane(map);
                parentFrame.mainPanel.add(scrol, "makeAppointmentPanel");
                parentFrame.cardLayout.show(parentFrame.mainPanel, "makeAppointmentPanel");
                parentFrame.mainPanel.revalidate();
                parentFrame.mainPanel.repaint();
            }
        });

        loadAppointments();
    }

    private void loadAppointments() {
        removeAppointmentPanels();
        appointmentCount = 0; 
        
        List<Appointment> appointments = MainFrame.getLocalAppointments();
        
        for (Appointment appointment : appointments) {
            AppointmentPanel panel = new AppointmentPanel();
            
            panel.setDate(appointment.getDate());
            panel.setTime(appointment.getTime());
            panel.setType(appointment.getType().toString()); 
            
            panel.setBounds(20, 20 + (appointmentCount++) * 140, 400, 150);
            add(panel);
        }
        
        revalidate();
        repaint();
        int preferredHeight = 20 + appointmentCount * 140;
        setPreferredSize(new Dimension(getPreferredSize().width, preferredHeight));
    }
    

    private void removeAppointmentPanels() {
        Component[] components = getComponents();
        for (Component component : components) {
            if (component instanceof AppointmentPanel) {
                remove(component);
            }
        }
    }

    public void refreshAppointments() {
        loadAppointments();
    }
}