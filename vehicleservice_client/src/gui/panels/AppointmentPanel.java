package gui.panels;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JPanel;



public class AppointmentPanel extends JPanel {


	private static final long serialVersionUID = 1L;
	private JLabel date;
	private JLabel time;
	private JLabel type;
	
	public AppointmentPanel() {
		
		setBackground(new Color(8, 100, 168));
		setForeground(new Color(0, 0,0));
		setLayout(null);
		
		JLabel appLbl = new JLabel("");
		appLbl.setText("TERMIN");
		appLbl.setFont(new Font("Constantia", Font.BOLD | Font.ITALIC, 16));
		appLbl.setBounds(10, 18, 140, 28);
		add(appLbl);
		
		
		JLabel dateLbl = new JLabel("");
		dateLbl.setText("~Datum:");
		dateLbl.setFont(new Font("Constantia", Font.ITALIC, 14));
		dateLbl.setBounds(40, 56, 150, 28);
		add(dateLbl);
		
		JLabel timeLbl = new JLabel("");
		timeLbl.setText("~Vrijeme:");
		timeLbl.setFont(new Font("Constantia", Font.ITALIC, 14));
		timeLbl.setBounds(40, 88, 150, 28);
		add(timeLbl);
		

		JLabel typeLbl = new JLabel("");
		typeLbl.setText("~Vrsta usluge:");
		typeLbl.setFont(new Font("Constantia", Font.ITALIC, 14));
		typeLbl.setBounds(40, 120, 150, 28);
		add(typeLbl);
		
		this.date= new JLabel("");
		date.setFont(new Font("Constantia", Font.ITALIC, 14));
		date.setBounds(223, 56, 188, 28);
		add(date);
		
		this.time = new JLabel("");
		time.setFont(new Font("Constantia", Font.ITALIC, 14));
		time.setBounds(223, 88, 188, 28);
		add(time);

		this.type = new JLabel("");
		type.setFont(new Font("Constantia", Font.ITALIC, 14));
		type.setBounds(223, 120, 188, 28);
		add(type);
		
		
	}
	

	
	public void setDate(String d) {
		date.setText(d);
	}

	public void setTime(String t) {
		time.setText(t);
	}
	
	public void setType(String t) {
		type.setText(t);
	}

}



