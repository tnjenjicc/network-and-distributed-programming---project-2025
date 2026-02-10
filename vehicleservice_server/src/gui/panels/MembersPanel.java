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
import rest.UserRESTService;
import util.LoggerConfig;

public class MembersPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private List<User> users;
	
    private static final Logger logger = LoggerConfig.getLogger(MembersPanel.class);
	
	
	public MembersPanel(List<User> users) {
		this.users=users;
		
		setBackground(new Color(74, 138, 186));
		setForeground(new Color(0, 0,0));
		setLayout(null);
		
		String[] columnNames = {"Korisnicko ime", "Ime", "Prezime", "Adresa", "Broj telefona", "Email"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);
        JTable usersTable = new JTable(tableModel);
        usersTable.setSelectionMode(ListSelectionModel.SINGLE_INTERVAL_SELECTION);
        loadUsersIntoTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(usersTable);
		scrollPane.setBounds(50, 48, 500, 200);
        add(scrollPane, BorderLayout.CENTER);

        JButton blocktButton = new JButton("Blokiraj klijenta");
        blocktButton.setFont(new Font("Constantia", Font.PLAIN, 15));
        blocktButton.setForeground(new Color(255, 255, 255));
        blocktButton.setBackground(new Color(8, 100, 168));
        blocktButton.setBounds(50, 268, 150, 25);
        add(blocktButton);

        blocktButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selectedRow = usersTable.getSelectedRow();
                if (selectedRow != -1) {
                    String username = (String) tableModel.getValueAt(selectedRow, 0);
                    try {
                        UserRESTService.blockUser(username);
                        tableModel.removeRow(selectedRow);
                    } catch (IOException ex) {
                    	logger.log(Level.WARNING, "Error while blocking the client: " + ex.getMessage(), ex);
                    }
                }
            }
        });
        

    }

    private void loadUsersIntoTable(DefaultTableModel tableModel) {
        try {
        for (User user : users) {
            Object[] rowData = {user.getUsername(), user.getFirstName(), user.getLastName(), user.getAddress(),user.getPhoneNumber(), user.getEmail()};
            tableModel.addRow(rowData);
        }
        } catch(Exception e) {
			logger.log(Level.WARNING,e.fillInStackTrace().toString());
        	JOptionPane.showMessageDialog(this, "Error loading clients", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
