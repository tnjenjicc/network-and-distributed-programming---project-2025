package gui.panels;

import javax.swing.JPanel;

import model.VehiclePart;

import java.awt.Color;
import java.awt.Dimension;
import java.util.List;


public class PartsPanel extends JPanel {

	private static final long serialVersionUID = 1L;

	public PartsPanel(List<VehiclePart> parts) {

		setBackground(new Color(74, 138, 186));
		setForeground(new Color(0, 0,0));
		setLayout(null);
		
		int count=0;
		

        for (VehiclePart part : parts) {
        	PartPanel panel = new PartPanel(part);
        	panel.setBounds(15, 20 + (count++)*320, 600, 300);
        	this.add(panel);
            }
		
        int preferredHeight = 20 + count * 320; 
        setPreferredSize(new Dimension(getPreferredSize().width, preferredHeight));
        revalidate();
        repaint();	
	}
}

