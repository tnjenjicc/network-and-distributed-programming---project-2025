package gui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;

import gui.panels.AppointmentsPanel;
import gui.panels.ChatsPanel;
import gui.panels.ServiceHistoryPanel;
import model.Appointment;
import model.User;


import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class MainFrame extends JFrame {
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	public JPanel mainPanel;
	public CardLayout cardLayout; 
    private User user;
    
    private static List<Appointment> localAppointments = new ArrayList<>();
    
    public MainFrame(User user) { 
    	this.user = user;
    	
    	setTitle("Client");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(833, 463);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
	
		
		JPanel noviPanel = new JPanel();
		noviPanel.setBackground(new Color(74, 138, 186));
		noviPanel.setBounds(0, 65, 158, 362);
		contentPane.add(noviPanel);
		noviPanel.setLayout(null);
		
		JPanel titlePanel = new JPanel();
		titlePanel.setBackground(new Color(74, 138, 186));
		titlePanel.setBounds(0, 0, 819, 65);
		contentPane.add(titlePanel);
		titlePanel.setLayout(null);
		
		JLabel ttl = new JLabel("Dobrodošli " + user.getUsername());
		ttl.setForeground(new Color(204, 204, 204));
		ttl.setFont(new Font("Constantia", Font.BOLD, 20));
		ttl.setBounds(50, 30, 300, 30);
		titlePanel.add(ttl);

        
		JButton appointmentsButton = new JButton("Termini");
		appointmentsButton.setFont(new Font("Constantia", Font.BOLD, 12));
		appointmentsButton.addActionListener(new ActionListener() {
			 @Override
	            public void actionPerformed(ActionEvent e) {
					AppointmentsPanel bp=new AppointmentsPanel(MainFrame.this);
					JScrollPane scrol=new JScrollPane(bp);
					mainPanel.add(scrol,"appointmentsPanel");
					cardLayout.show(mainPanel, "appointmentsPanel");
					mainPanel.revalidate();
					mainPanel.repaint();
	            }
		});
		appointmentsButton.setForeground(new Color(204, 204, 204));
		appointmentsButton.setBackground(new Color(74, 138, 186));
		appointmentsButton.setBounds(0, 0, 158, 41);
		noviPanel.add(appointmentsButton);
		
        
		JButton historyButton = new JButton("Istorija servisa");
		historyButton.setFont(new Font("Constantia", Font.BOLD, 12));
		historyButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ServiceHistoryPanel shp=new ServiceHistoryPanel(user);
				JScrollPane scrol=new JScrollPane(shp);
				mainPanel.add(scrol,"historyPanel");
				cardLayout.show(mainPanel, "historyPanel");
				mainPanel.revalidate();
				mainPanel.repaint();
				
			}
		});
		historyButton.setForeground(new Color(204, 204, 204));
		historyButton.setBackground(new Color(74, 138, 186));
		historyButton.setBounds(0, 41, 158, 41);
		noviPanel.add(historyButton);
		
		
		JButton chatButton = new JButton("Ćaskanje");
		chatButton.setFont(new Font("Constantia", Font.BOLD, 12));
		chatButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ChatsPanel cp=new ChatsPanel(user);
				JScrollPane scrol=new JScrollPane(cp);
				mainPanel.add(scrol,"chatsPanel");
				cardLayout.show(mainPanel, "chatsPanel");
				mainPanel.revalidate();
				mainPanel.repaint();
				
			}
		});
		chatButton.setForeground(new Color(204, 204, 204));
		chatButton.setBackground(new Color(74, 138, 186));
		chatButton.setBounds(0, 82, 158, 41);
		noviPanel.add(chatButton);
        
        
		cardLayout=new CardLayout();
		mainPanel = new JPanel(cardLayout);
		mainPanel.setBackground(new Color(74, 138, 186));
		mainPanel.setBounds(158, 65, 661, 1000);

		
		JScrollPane scrollPane = new JScrollPane(mainPanel);
		scrollPane.setBounds(158, 65, 661, 362);
		contentPane.add(scrollPane);
		cardLayout.show(mainPanel, "defaultPanel");
        
        
    }
    
    public User getCurrentUser() {
        return user;
    }
    
    public static void addLocalAppointment(Appointment appointment) {
        localAppointments.add(appointment);
    }
    
    public static List<Appointment> getLocalAppointments() {
        return new ArrayList<>(localAppointments);
    }
    
    public static void removeLocalAppointment(Appointment appointment) {
        localAppointments.remove(appointment);
    }
}



