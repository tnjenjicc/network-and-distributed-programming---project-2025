package gui.panels;

import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.net.URL;
import java.util.Base64;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import model.VehiclePart;
import rest.Client;

public class PartPanel extends JPanel{

	private static final long serialVersionUID = 1L;
	private VehiclePart part;
	
	public PartPanel(VehiclePart part) {
		this.part=part;
		
		setBackground(new Color(8, 100, 168));
		setForeground(new Color(204, 204, 204));
		setLayout(null);
		
		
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
		
		JLabel mnfcLbl = new JLabel("");
		mnfcLbl.setText("~Proizvođač:");
		mnfcLbl.setFont(new Font("Constantia", Font.ITALIC, 14));
		mnfcLbl.setBounds(40, 152, 150, 28);
		mnfcLbl.setForeground(new Color(204, 204, 204));
		add(mnfcLbl);
		
		JLabel priceLbl = new JLabel("");
		priceLbl.setText("~Cijena:");
		priceLbl.setFont(new Font("Constantia", Font.ITALIC, 14));
		priceLbl.setBounds(40, 184, 150, 28);
		priceLbl.setForeground(new Color(204, 204, 204));
		add(priceLbl);
		
		
		JLabel descLbl = new JLabel("");
		descLbl.setText("~Opis:");
		descLbl.setFont(new Font("Constantia", Font.ITALIC, 14));
		descLbl.setBounds(40, 216, 150, 28);
		descLbl.setForeground(new Color(204, 204, 204));
		add(descLbl);
		
		JLabel imageLbl = new JLabel("");
		imageLbl.setText("~Slika:");
		imageLbl.setFont(new Font("Constantia", Font.ITALIC, 14));
		imageLbl.setBounds(401, 250, 157, 28);
		imageLbl.setForeground(new Color(204, 204, 204));
		add(imageLbl);
		
		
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
		
		JLabel mnfc = new JLabel("");
		mnfc.setFont(new Font("Constantia", Font.ITALIC, 14));
		mnfc.setBounds(223, 152, 188, 28);
		mnfc.setForeground(new Color(204, 204, 204));
		add(mnfc);
		
		JLabel price = new JLabel("");
		price.setFont(new Font("Constantia", Font.ITALIC, 14));
		price.setBounds(223, 184, 188, 28);
		price.setForeground(new Color(204, 204, 204));
		add(price);
		
		
		JLabel desc = new JLabel("");
		desc.setFont(new Font("Constantia", Font.ITALIC, 14));
		desc.setBounds(223, 216, 188, 28);
		desc.setForeground(new Color(204, 204, 204));
		add(desc);
		
		
		
		JLabel imageLabel;

		try {
		    ImageIcon resizedIcon = loadImageSafely(part.getImageUrl(), 150, 200);
		    
		    if (resizedIcon != null) {
		        imageLabel = new JLabel(resizedIcon);
		    } else {
		        imageLabel = new JLabel("Slika nije dostupna");
		        imageLabel.setHorizontalAlignment(JLabel.CENTER);
		        imageLabel.setForeground(new Color(204, 204, 204));
		    }
		} catch (Exception e) {
		    imageLabel = new JLabel("Greška pri učitavanju");
		    imageLabel.setHorizontalAlignment(JLabel.CENTER);
		    imageLabel.setForeground(new Color(255, 100, 100));
		}

		imageLabel.setBounds(408, 40, 150, 200);
		add(imageLabel);
	    
		
		number.setText(part.getNumber());
		name.setText(part.getName());
		mnfc.setText(part.getManufacturer());
		price.setText(String.valueOf(part.getPrice()));
		desc.setText(part.getDescription());
		

		
		
		
		JButton deleteBtn = new JButton("Obriši");
		deleteBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            	boolean success = Client.deletePartFromServer(part.getName()); 
                if (success) {
                    JOptionPane.showMessageDialog(PartPanel.this, 
                            "Dio uspješno obrisan.");
                } else {
                    JOptionPane.showMessageDialog(PartPanel.this, 
                            "Greška pri brisanju dijela.");
                }
            }
                
        });
		deleteBtn.setForeground(new Color(255, 255, 255));
		deleteBtn.setFont(new Font("Constantia", Font.BOLD, 10));
		deleteBtn.setBackground(new Color(74, 138, 186));
		deleteBtn.setBounds(40, 250, 103, 28);
		add(deleteBtn);


	}

	private ImageIcon loadImageSafely(String imageSource, int width, int height) {
	    if (imageSource == null || imageSource.trim().isEmpty()) {
	        return null;
	    }
	    
	    try {
	        if (imageSource.startsWith("http://") || imageSource.startsWith("https://")) {
	            URL imageUrl = new URL(imageSource);
	            ImageIcon imageIcon = new ImageIcon(imageUrl);
	            
	            if (imageIcon.getIconWidth() > 0) {
	                Image image = imageIcon.getImage();
	                Image resizedImage = image.getScaledInstance(width, height, Image.SCALE_SMOOTH);
	                return new ImageIcon(resizedImage);
	            }
	        } else {
	            String cleanBase64 = imageSource.replaceAll("[^A-Za-z0-9+/=]", "");
	            if (!cleanBase64.isEmpty()) {
	                byte[] decodedBytes = Base64.getDecoder().decode(cleanBase64);
	                ImageIcon imageIcon = new ImageIcon(decodedBytes);
	                Image image = imageIcon.getImage();
	                Image resizedImage = image.getScaledInstance(width, height, Image.SCALE_SMOOTH);
	                return new ImageIcon(resizedImage);
	            }
	        }
	    } catch (Exception e) {
	        System.err.println("Greška pri učitavanju slike: " + e.getMessage());
	    }
	    
	    return null;
	}

}
