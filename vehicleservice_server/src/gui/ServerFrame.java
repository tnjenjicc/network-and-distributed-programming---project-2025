package gui;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;
import javax.swing.border.EmptyBorder;

import gui.panels.AppointmentsPanel;
import gui.panels.ChatsPanel;
import gui.panels.MembersPanel;
import gui.panels.OffersPanel;
import gui.panels.PartsPanel;
import gui.panels.RequestsPanel;
import model.Appointment;
import model.Offer;
import model.User;
import model.VehiclePart;
import rest.Client;
import server.Server;



public class ServerFrame extends JFrame {
	
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JPanel mainPanel;
	private CardLayout cardLayout;
	public static Map<String, List<Offer>> offers= new HashMap<>();
	public static List<VehiclePart> ourParts = new ArrayList<>();
	public static List<User> clients = new ArrayList<>();
	public static List<User> requests = new ArrayList<>();
	public static List<Appointment> appointments = new ArrayList<>();

	
	public ServerFrame() {
		setTitle("Vehicle service");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 833, 463);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		
		new Server().start();
		offers=Server.offers;
		
        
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
		
		JLabel ttl = new JLabel("Dobrodošli");
		ttl.setForeground(new Color(204, 204, 204));
		ttl.setFont(new Font("Constantia", Font.BOLD, 20));
		ttl.setBounds(50, 30, 300, 30);
		titlePanel.add(ttl);
		
		
		JButton offersBtn = new JButton("Ponude");
		offersBtn.setFont(new Font("Constantia", Font.BOLD, 12));
		offersBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				OffersPanel op=new OffersPanel(offers);
				JScrollPane scrol=new JScrollPane(op);
				mainPanel.add(scrol,"offersPanel");
				cardLayout.show(mainPanel, "offersPanel");
				mainPanel.revalidate();
				mainPanel.repaint();
				
			}
		});
		offersBtn.setForeground(new Color(204, 204, 204));
		offersBtn.setBackground(new Color(74, 138, 186));
		offersBtn.setBounds(0, 0, 158, 41);
		noviPanel.add(offersBtn);
        
        
		
		JButton ourPartsBtn = new JButton("Dijelovi");
		ourPartsBtn.setFont(new Font("Constantia", Font.BOLD, 12));
		ourPartsBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ourParts = Client.getPartsFromServer();
				PartsPanel op=new PartsPanel(ourParts);
				JScrollPane scrol=new JScrollPane(op);
				mainPanel.add(scrol,"ourPartsPanel");
				cardLayout.show(mainPanel, "ourPartsPanel");
				mainPanel.revalidate();
				mainPanel.repaint();
				
			}
		});
		ourPartsBtn.setForeground(new Color(204, 204, 204));
		ourPartsBtn.setBackground(new Color(74, 138, 186));
		ourPartsBtn.setBounds(0, 41, 158, 41);
		noviPanel.add(ourPartsBtn);
		
		
		JButton reqBtn = new JButton("Zahtjevi");
		reqBtn.setFont(new Font("Constantia", Font.BOLD, 12));
		reqBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				requests = Client.getRequestsFromServer();
				RequestsPanel mp=new RequestsPanel(requests);
				JScrollPane scrol=new JScrollPane(mp);
				mainPanel.add(scrol,"requestsPanel");
				cardLayout.show(mainPanel, "requestsPanel");
				mainPanel.revalidate();
				mainPanel.repaint();
				
			}
		});
		reqBtn.setForeground(new Color(204, 204, 204));
		reqBtn.setBackground(new Color(74, 138, 186));
		reqBtn.setBounds(0, 82, 158, 41);
		noviPanel.add(reqBtn);
		
		
		JButton membersBtn = new JButton("Klijenti");
		membersBtn.setFont(new Font("Constantia", Font.BOLD, 12));
		membersBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				clients = Client.getUsersFromServer();
				MembersPanel mp=new MembersPanel(clients);
				JScrollPane scrol=new JScrollPane(mp);
				mainPanel.add(scrol,"clientsPanel");
				cardLayout.show(mainPanel, "clientsPanel");
				mainPanel.revalidate();
				mainPanel.repaint();
				
			}
		});
		membersBtn.setForeground(new Color(204, 204, 204));
		membersBtn.setBackground(new Color(74, 138, 186));
		membersBtn.setBounds(0, 123, 158, 41);
		noviPanel.add(membersBtn);
		
		JButton appointmentsBtn = new JButton("Termini");
		appointmentsBtn.setFont(new Font("Constantia", Font.BOLD, 12));
		appointmentsBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				appointments = Client.getAppointmentsFromServer();
				AppointmentsPanel ap=new AppointmentsPanel(appointments);
				JScrollPane scrol=new JScrollPane(ap);
				mainPanel.add(scrol,"appointmentsPanel");
				cardLayout.show(mainPanel, "appointmentsPanel");
				mainPanel.revalidate();
				mainPanel.repaint();
				
			}
		});
		appointmentsBtn.setForeground(new Color(204, 204, 204));
		appointmentsBtn.setBackground(new Color(74, 138, 186));
		appointmentsBtn.setBounds(0, 164, 158, 41);
		noviPanel.add(appointmentsBtn);
		
		JButton chatsBtn = new JButton("Ćaskanje");
		chatsBtn.setFont(new Font("Constantia", Font.BOLD, 12));
		chatsBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ChatsPanel ap=new ChatsPanel();
				JScrollPane scrol=new JScrollPane(ap);
				mainPanel.add(scrol,"chatsPanel");
				cardLayout.show(mainPanel, "chatsPanel");
				mainPanel.revalidate();
				mainPanel.repaint();
				
			}
		});
		chatsBtn.setForeground(new Color(204, 204, 204));
		chatsBtn.setBackground(new Color(74, 138, 186));
		chatsBtn.setBounds(0, 205, 158, 41);
		noviPanel.add(chatsBtn);
		

		cardLayout=new CardLayout();
		mainPanel = new JPanel(cardLayout);
		mainPanel.setBackground(new Color(74, 138, 186));
		mainPanel.setBounds(158, 65, 661, 1000);
		
		JScrollPane scrollPane = new JScrollPane(mainPanel);
		scrollPane.setBounds(158, 65, 661, 362);
		contentPane.add(scrollPane);
		cardLayout.show(mainPanel, "defaultPanel");

	}
   
	
	
	public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                    new ServerFrame().setVisible(true);
            }
        });
    }
}