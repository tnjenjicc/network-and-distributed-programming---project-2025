package gui.panels;

import javax.swing.JPanel;

import client.Client;
import model.Order;
import mq.RouterReceiver;

import java.awt.Color;
import java.awt.Dimension;

public class OrdersPanel extends JPanel {

	private static final long serialVersionUID = 1L;

	public OrdersPanel(Client supplier) {

		setBackground(new Color(74, 138, 186));
		setForeground(new Color(0, 0,0));
		setLayout(null);
		Order order;
		int count=0;
		
		
		while((order=RouterReceiver.ordersList.poll()) != null) {
			OrderPanel panel = new OrderPanel(supplier, order);
			panel.setBounds(15, 20 + (count++)*320, 600, 300);
        	this.add(panel);
		}
        int preferredHeight = 20 + count * 320; 
        setPreferredSize(new Dimension(getPreferredSize().width, preferredHeight));
        revalidate();
        repaint();
			
	}
}
