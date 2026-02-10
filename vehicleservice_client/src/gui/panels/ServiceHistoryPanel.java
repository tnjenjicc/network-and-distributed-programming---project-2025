package gui.panels;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;


import model.ServiceHistoryItem;
import model.ServiceType;
import model.Status;
import model.User;
import rest.Client;

import java.awt.*;
import java.util.List;

public class ServiceHistoryPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private JTable table;
    private DefaultTableModel tableModel;
    private User user;
    

	
    public ServiceHistoryPanel(User user) {
    	this.user = user;
    	
        setLayout(new BorderLayout());
        setBackground(new Color(74, 138, 186));
        setLayout(null);

        String[] columnNames = {"Datum", "Vrijeme", "Vrsta usluge", "Status", "Opis"};
        tableModel = new DefaultTableModel(columnNames, 0);
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(50, 50, 550, 200);
        add(scrollPane, BorderLayout.NORTH);

        loadServiceHistory();

    }

    private void loadServiceHistory() {
        tableModel.setRowCount(0);
        

        List<ServiceHistoryItem> historyItems = Client.getServiceHistory(
            user.getUsername()
        );

        for (ServiceHistoryItem item : historyItems) {
            String date = item.getAppointment().getDate();
            String time = item.getAppointment().getTime();
            String serviceType = getServiceTypeDisplay(item.getAppointment().getType());
            String status = getStatusDisplay(item.getStatus());
            String description = item.getDescription();

            tableModel.addRow(new Object[]{date, time, serviceType, status, description});
        }
    }

    private String getServiceTypeDisplay(ServiceType type) {
        switch (type) {
            case REGULAR_SERVICE:
                return "Redovni servis";
            case REPAIR:
                return "Popravka";
            default:
                return type.toString();
        }
    }

    private String getStatusDisplay(Status status) {
        switch (status) {
            case COMPLETED:
                return "Završeno";
            case CANCELLED:
                return "Otkazano";
            default:
                return status.toString();
        }
    }

}

