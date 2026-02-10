package gui;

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
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

import client.Client;
import model.VehiclePart;
import services.PartsService;
import util.LoggerConfig;

public class PartsFrame extends JFrame {
    private static final long serialVersionUID = 1L;

    private Client supplier;
    private List<VehiclePart> parts;

    private static final Logger logger = LoggerConfig.getLogger(PartsFrame.class);

    public PartsFrame(Client supplier) {
        this.supplier = supplier;
        getContentPane().setFont(new Font("Constantia", Font.PLAIN, 10));
        setTitle("Supplier");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 450);
        setLocationRelativeTo(null);

        getContentPane().setBackground(new Color(74, 138, 186));
        getContentPane().setLayout(null);
        
        JLabel titleLabel = new JLabel("Dobrodošli " + supplier.getUsername());
        titleLabel.setBackground(new Color(204, 204, 204));
        titleLabel.setForeground(new Color(204, 204, 204));
        titleLabel.setFont(new Font("Constantia", Font.BOLD, 20));
        titleLabel.setBounds(50, 30, 300, 30);
        getContentPane().add(titleLabel);

        JLabel quesLabel = new JLabel("Koje dijelove želite dobavljati?");
        quesLabel.setBackground(new Color(204, 204, 204));
        quesLabel.setForeground(new Color(204, 204, 204));
        quesLabel.setFont(new Font("Constantia", Font.PLAIN, 15));
        quesLabel.setBounds(50, 60, 300, 30);
        getContentPane().add(quesLabel);

        String[] columnNames = { "Broj", "Naziv", "Cijena" };
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);

        JTable table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(50, 100, 300, 200);
        getContentPane().add(scrollPane, BorderLayout.CENTER);

        loadPartsIntoTable(tableModel);

        JButton confirmButton = new JButton("Potvrdi");
        confirmButton.setFont(new Font("Constantia", Font.PLAIN, 15));
        confirmButton.setForeground(new Color(255, 255, 255));
        confirmButton.setBackground(new Color(8, 100, 168));
        confirmButton.setBounds(50, 320, 150, 25);
        getContentPane().add(confirmButton);

        confirmButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int[] selectedRows = table.getSelectedRows();
                for (int row : selectedRows) {
                    VehiclePart selectedPart = parts.get(row);
                    supplier.addPart(selectedPart);
                }
                supplier.sendOfferToServer();
                JOptionPane.showMessageDialog(PartsFrame.this, "Dijelovi dostupni za poručivanje");

                OrdersFrame ordersFrame = new OrdersFrame(supplier);
                ordersFrame.setVisible(true);
                dispose();
            }
        });
    }

    private void loadPartsIntoTable(DefaultTableModel tableModel) {
        try {
            PartsService.loadPartsFromLinksFile();
            
            parts = PartsService.getAllParts();
            
            for (VehiclePart part : parts) {
                Object[] rowData = { part.getNumber(), part.getName(), part.getPrice() };
                tableModel.addRow(rowData);
            }
            
            logger.info("Učitano je " + parts.size() + " dijelova u tabelu");
            
        } catch (Exception e) {
            logger.log(Level.WARNING, "Error while loading parts into table: " + e.getMessage(), e);
            JOptionPane.showMessageDialog(this, "Error while loading parts", "Error", JOptionPane.ERROR_MESSAGE);
            
            try {
                parts = supplier.getAvailableParts();
                for (VehiclePart part : parts) {
                    Object[] rowData = { part.getNumber(), part.getName(), part.getPrice() };
                    tableModel.addRow(rowData);
                }
            } catch (IOException ioException) {
                logger.log(Level.SEVERE, "Failed to load parts from both PartsService and server", ioException);
            }
        }
    }
}