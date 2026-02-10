package gui.panels;

import javax.swing.JPanel;

import gui.ServerFrame;
import model.Offer;

import java.awt.Color;
import java.awt.Dimension;
import java.util.List;
import java.util.Map;


public class OffersPanel extends JPanel {

	private static final long serialVersionUID = 1L;

	public OffersPanel(Map<String, List<Offer>> offers) {

		setBackground(new Color(74, 138, 186));
		setForeground(new Color(0, 0,0));
		setLayout(null);
		
		int count=0;
		
		for (Map.Entry<String, List<Offer>> entry : ServerFrame.offers.entrySet()) {
            String supplier = entry.getKey();
            
            List<Offer> offerList = entry.getValue();
            for (Offer offer : offerList) {
                OfferPanel panel = new OfferPanel(supplier, offer);
                panel.setBounds(15, 20 + (count++)*320, 600, 300);
            	this.add(panel);
            }
		}
		
        int preferredHeight = 20 + count * 320; 
        setPreferredSize(new Dimension(getPreferredSize().width, preferredHeight));
        revalidate();
        repaint();	
	}
	


}
