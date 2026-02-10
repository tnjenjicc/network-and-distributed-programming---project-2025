package gui.panels;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;

import client.Client;
import gui.OrdersFrame;
import model.Order;
import model.ReceiptItem;

public class OrderPanel extends JPanel{

	private static final long serialVersionUID = 1L;
	
	public OrderPanel(Client supplier, Order order) {
		
		setBackground(new Color(8, 100, 168));
		setForeground(new Color(204, 204, 204));
		setLayout(null);
		
		JLabel partLbl = new JLabel("");
		partLbl.setText("DIO");
		partLbl.setFont(new Font("Constantia", Font.BOLD | Font.ITALIC, 16));
		partLbl.setBounds(10, 56, 140, 28);
		partLbl.setForeground(new Color(204, 204, 204));
		add(partLbl);
		
		
		JLabel numberLbl = new JLabel("");
		numberLbl.setText("~Šifra:");
		numberLbl.setFont(new Font("Constantia", Font.ITALIC, 14));
		numberLbl.setBounds(40, 88, 150, 28);
		numberLbl.setForeground(new Color(204, 204, 204));
		add(numberLbl);
		
		JLabel nameLbl = new JLabel("");
		nameLbl.setText("~Naziv:");
		nameLbl.setFont(new Font("Constantia", Font.ITALIC, 14));
		nameLbl.setBounds(40, 120, 150, 28);
		nameLbl.setForeground(new Color(204, 204, 204));
		add(nameLbl);
		
		JLabel priceLbl = new JLabel("");
		priceLbl.setText("~Cijena:");
		priceLbl.setFont(new Font("Constantia", Font.ITALIC, 14));
		priceLbl.setBounds(40, 152, 150, 28);
		priceLbl.setForeground(new Color(204, 204, 204));
		add(priceLbl);
		
		JLabel quantityLbl = new JLabel("");
		quantityLbl.setText("~Količina: ");
		quantityLbl.setFont(new Font("Constantia", Font.ITALIC, 14));
		quantityLbl.setBounds(40, 184, 150, 28);
		quantityLbl.setForeground(new Color(204, 204, 204));
		add(quantityLbl);
		
		
		
		
		JLabel number= new JLabel("");
		number.setFont(new Font("Constantia", Font.ITALIC, 14));
		number.setBounds(223, 88, 188, 28);
		number.setForeground(new Color(204, 204, 204));
		add(number);
		
		JLabel name = new JLabel("");
		name.setFont(new Font("Constantia", Font.ITALIC, 14));
		name.setBounds(223, 120, 188, 28);
		name.setForeground(new Color(204, 204, 204));
		add(name);
		
		JLabel price = new JLabel("");
		price.setFont(new Font("Constantia", Font.ITALIC, 14));
		price.setBounds(223, 152, 188, 28);
		price.setForeground(new Color(204, 204, 204));
		add(price);
		
		
		JLabel quantity = new JLabel("");
		quantity.setFont(new Font("Constantia", Font.ITALIC, 14));
		quantity.setBounds(223, 178, 188, 28);
		quantity.setForeground(new Color(204, 204, 204));
		add(quantity);
		
		
		number.setText(order.getNumber());
		name.setText(order.getName());
		price.setText(String.valueOf(order.getPrice()));
		quantity.setText(String.valueOf(order.getQuantity()));

		
		JButton acceptBtn = new JButton("Prihvati");
		acceptBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                supplier.sendPartToServer(order.getName());
                OrdersFrame.item.add(new ReceiptItem(order.getName(), order.getQuantity()));
                setVisible(false);
            }
        });
		acceptBtn.setForeground(new Color(255, 255, 255));
		acceptBtn.setFont(new Font("Constantia", Font.BOLD, 10));
		acceptBtn.setBackground(new Color(74, 138, 186));
		acceptBtn.setBounds(421, 152, 103, 28);
		add(acceptBtn);

		
		JButton denyBtn = new JButton("Odbij");
		denyBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	setVisible(false);
                
            }
        });
		denyBtn.setForeground(new Color(255, 255, 255));
		denyBtn.setFont(new Font("Constantia", Font.BOLD, 10));
		denyBtn.setBackground(new Color(74, 138, 186));
		denyBtn.setBounds(421, 184, 103, 28);
		add(denyBtn);
	}

}
