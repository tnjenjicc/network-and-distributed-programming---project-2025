package gui.panels;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import gui.ServerFrame;
import model.Offer;
import mq.RouterSender;
import util.LoggerConfig;


public class OfferPanel extends JPanel{

	private static final long serialVersionUID = 1L;
	private JTextField quantityFiled;

    private static final Logger logger = LoggerConfig.getLogger(OfferPanel.class);
	
	public OfferPanel(String supplier, Offer offer) {
		
		setBackground(new Color(8, 100, 168));
		setForeground(new Color(204, 204, 204));
		setLayout(null);
		
		
		JLabel supplierLbl = new JLabel("");
		supplierLbl.setText("DOBAVLJAC: " + supplier);
		supplierLbl.setFont(new Font("Constantia", Font.BOLD | Font.ITALIC, 16));
		supplierLbl.setBounds(10, 18, 278, 28);
		supplierLbl.setForeground(new Color(204, 204, 204));
		add(supplierLbl);
		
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
		quantityLbl.setText("~Količina:");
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
		
	
		
		
		quantityFiled = new JTextField();
		quantityFiled.setFont(new Font("Constantia", Font.PLAIN, 10));
		quantityFiled.setBackground(new Color(255, 255, 255));
		quantityFiled.setForeground(new Color(0, 0, 0));
		quantityFiled.setBounds(223, 184, 66, 25);
        add(quantityFiled);
		
		number.setText(offer.getNumber());
		name.setText(offer.getName());
		price.setText(String.valueOf(offer.getPrice()));

		
		JButton orderBtn = new JButton("Naruči");
		OfferPanel panel=this;
		orderBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String qtyText = quantityFiled.getText();
                if (qtyText.isEmpty()) {
                	JOptionPane.showMessageDialog(null, "Unesite količinu.");
                    return;
                }
                try {
                    int quantity = Integer.parseInt(qtyText);
                    if (quantity <= 0) {
                    	JOptionPane.showMessageDialog(null, "Količina mora biti pozitivan broj.");
                        return;
                    }
                    else {
                    	offer.setQuantity(quantity);
                    	if(ServerFrame.offers.containsKey(supplier)) {
                    		ServerFrame.offers.get(supplier).add(offer);
                    		List<Offer> existingOffers = ServerFrame.offers.get(supplier);
                    	    boolean offerExists = false;

                    	    for (Offer existingOffer : existingOffers) {
                    	        if (existingOffer.getName().equals(offer.getName())) {
                    	            existingOffer.setQuantity(existingOffer.getQuantity() + offer.getQuantity()); 
                    	            offerExists = true;
                    	            break;
                    	        }
                    	    }
                    	}      
                    	else {
                    		List<Offer> parts = new ArrayList<>();
                    		parts.add(offer);
                    		ServerFrame.offers.put(supplier, parts);
                    		}
                    	confirmOrder();
                    		
                    }
                    JOptionPane.showMessageDialog(null, "Naručeno " + quantity + " dijelova '" + offer.getName() + "' od dobavljača " + supplier + ".");

                } catch (NumberFormatException ex) {
                    logger.log(Level.WARNING, "Invalid quantity input: " + qtyText, ex);
                    JOptionPane.showMessageDialog(null, "Količina mora biti broj.");
                }
            }
        });
		orderBtn.setForeground(new Color(255, 255, 255));
		orderBtn.setFont(new Font("Constantia", Font.BOLD, 10));
		orderBtn.setBackground(new Color(74, 138, 186));
		orderBtn.setBounds(432, 216, 103, 28);
		add(orderBtn);

	}


	public void confirmOrder() {
	    try {
	        new RouterSender().sendOrderToSupplier();
	    } catch (Exception ex) {
	    	logger.log(Level.WARNING, "Greška prilikom slanja narudzbe dobavljacu: " + ex.getMessage(), ex);
	    }
	}

}
