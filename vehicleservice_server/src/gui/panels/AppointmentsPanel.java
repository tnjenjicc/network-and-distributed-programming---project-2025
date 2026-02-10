package gui.panels;

import java.awt.Color;
import java.awt.Dimension;
import java.util.List;

import javax.swing.JPanel;

import model.Appointment;
import rest.AppointmentRESTService;


public class AppointmentsPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private int appointmentCount = 0; 
	private AppointmentRESTService service;
	
	public AppointmentsPanel(List<Appointment> appointments) {

		setBackground(new Color(74, 138, 186));
		setForeground(new Color(0, 0,0));
		setLayout(null);
		
		int count=0;
		
        for (Appointment ap : appointments) {
            AppointmentPanel panel = new AppointmentPanel(ap);
            panel.setBounds(15, 20 + (count++)*320, 600, 300);
            this.add(panel);
        }

		
        int preferredHeight = 20 + count * 320; 
        setPreferredSize(new Dimension(getPreferredSize().width, preferredHeight));
        revalidate();
        repaint();	
	}
    

}
