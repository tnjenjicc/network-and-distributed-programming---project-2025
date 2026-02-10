package gui;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;

import bookkeepingservice.BookkeepingServiceInterface;
import client.Client;
import gui.panels.OrdersPanel;
import model.Receipt;
import model.ReceiptItem;
import mq.RouterReceiver;
import util.ConfigLoader;
import util.LoggerConfig;

public class OrdersFrame extends JFrame {
	
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JPanel mainPanel;
	private CardLayout cardLayout;
	public static List<ReceiptItem> item;
	private static Client supplier;
	
    private static final Logger logger = LoggerConfig.getLogger(OrdersFrame.class);
	
	
	public OrdersFrame(Client supplier) {
		setTitle("Supplier");
		this.item = new ArrayList<>();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 833, 463);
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
		
		JLabel ttl = new JLabel("Narudžbe");
		ttl.setForeground(new Color(204, 204, 204));
		ttl.setFont(new Font("Constantia", Font.BOLD, 20));
		ttl.setBounds(50, 30, 300, 30);
		titlePanel.add(ttl);
		
		try {
			RouterReceiver.getOrderFromVehicleServer(supplier);
		}
		catch (Exception e) {
        	logger.log(Level.WARNING,e.fillInStackTrace().toString());
		}
		
		
		JButton orderBtn = new JButton("Pregled narudžbi");
		orderBtn.setFont(new Font("Constantia", Font.BOLD, 12));
		orderBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				OrdersPanel op = new OrdersPanel(supplier);
				JScrollPane scrol = new JScrollPane(op);
				mainPanel.add(op,"ordersPanel");
				cardLayout.show(mainPanel, "ordersPanel");
				mainPanel.revalidate();
				mainPanel.repaint();
				
			}
		});
		orderBtn.setForeground(new Color(204, 204, 204));
		orderBtn.setBackground(new Color(74, 138, 186));
		orderBtn.setBounds(0, 0, 158, 41);
		noviPanel.add(orderBtn);
		
		
		JButton confirmBtn = new JButton("Zaključi narudžbe");
		confirmBtn.setFont(new Font("Constantia", Font.BOLD, 12));
		confirmBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Receipt receipt = new Receipt();
				for(ReceiptItem ri : OrdersFrame.item) {
					receipt.addItem(ri);
					System.out.println(ri);
				}
		        receipt.calculatePDV();
				String service = "BookkeepingService";
				try {
		            int port = Integer.parseInt(ConfigLoader.getProperty("REGISTRY_PORT"));
		            Registry registry = LocateRegistry.getRegistry(port);
					BookkeepingServiceInterface bsi = (BookkeepingServiceInterface) registry.lookup(service);
		            JOptionPane.showMessageDialog(OrdersFrame.this, 
			                "PDV: " + String.format("%.2f", receipt.getPDV()));
					bsi.saveReceipt(receipt);
				} catch (Exception ex) {
					 logger.log(Level.SEVERE, "Error during confirming orders", ex);
				}
				
				mainPanel.revalidate();
				mainPanel.repaint();
				
			}
		});
		confirmBtn.setForeground(new Color(204, 204, 204));
		confirmBtn.setBackground(new Color(74, 138, 186));
		confirmBtn.setBounds(0, 41, 158, 41);
		noviPanel.add(confirmBtn);
		

		cardLayout=new CardLayout();
		mainPanel = new JPanel(cardLayout);
		mainPanel.setBackground(new Color(74, 138, 186));
		mainPanel.setBounds(158, 65, 661, 1000);

		
		JScrollPane scrollPane = new JScrollPane(mainPanel);
		scrollPane.setBounds(158, 65, 661, 362);
		contentPane.add(scrollPane);
		cardLayout.show(mainPanel, "defaultPanel");

	}


	
}