package gui.panels;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

import model.User;
import rest.RequestRESTService;
import util.LoggerConfig;

public class RequestsPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private List<User> requests;

    private static final Logger logger = LoggerConfig.getLogger(RequestsPanel.class);
	
	
	public RequestsPanel(List<User> requests) {
		this.requests=requests;
		
		setBackground(new Color(74, 138, 186));
		setForeground(new Color(0, 0,0));
		setLayout(null);
		
		String[] columnNames = {"Korisnicko ime", "Ime", "Prezime", "Adresa", "Telefon", "Email"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
        JTable requestsTable = new JTable(tableModel);
        requestsTable.setSelectionMode(ListSelectionModel.SINGLE_INTERVAL_SELECTION);
        loadRequestsIntoTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(requestsTable);
		scrollPane.setBounds(50, 48, 500, 200);
        add(scrollPane, BorderLayout.CENTER);

        JButton acceptButton = new JButton("Prihvati zahtjev");
        acceptButton.setFont(new Font("Constantia", Font.PLAIN, 15));
        acceptButton.setForeground(new Color(255, 255, 255));
        acceptButton.setBackground(new Color(8, 100, 168));
        acceptButton.setBounds(50, 268, 150, 25);
        add(acceptButton);

        acceptButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = requestsTable.getSelectedRow();
                if (selectedRow != -1) {
                    String username = (String) tableModel.getValueAt(selectedRow, 0);
                    try {
                        RequestRESTService.acceptRequest(username);
                        tableModel.removeRow(selectedRow);
                    } catch (IOException ex) {
                    	logger.log(Level.WARNING, "Error while accepting request: " + ex.getMessage(), ex);
                    }
                }
            }
        });
        
		
        JButton rejectButton = new JButton("Odbij zahtjev");
        rejectButton.setFont(new Font("Constantia", Font.PLAIN, 15));
        rejectButton.setForeground(new Color(255, 255, 255));
        rejectButton.setBackground(new Color(8, 100, 168));
        rejectButton.setBounds(50, 302, 150, 25);
        add(rejectButton);

        rejectButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = requestsTable.getSelectedRow();
                if (selectedRow != -1) {
                    String username = (String) tableModel.getValueAt(selectedRow, 0);
                    try {
                    	RequestRESTService.deleteRequest(username);
                        tableModel.removeRow(selectedRow);
                    } catch (IOException ex) {
                    	logger.log(Level.WARNING, "Error while rejecting request: " + ex.getMessage(), ex);
                    }
                }
            }
        });

    }

    private void loadRequestsIntoTable(DefaultTableModel tableModel) {
        try {
        	tableModel.setRowCount(0);
        	for (User user : requests) {
        		Object[] rowData = {user.getUsername(), user.getFirstName(), user.getLastName(), user.getAddress(), user.getPhoneNumber(),  user.getEmail()};
        		tableModel.addRow(rowData);
        	}
        } catch (Exception e) {
            logger.log(Level.WARNING, "Error while loading requests into the table: " + e.getMessage(), e);
            JOptionPane.showMessageDialog(this, "Error loading requests", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
