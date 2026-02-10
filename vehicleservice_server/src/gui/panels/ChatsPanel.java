package gui.panels;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import util.LoggerConfig;
import java.util.logging.Logger;

public class ChatsPanel extends JPanel {

    private static final long serialVersionUID = 1L;
    private JTextField clientField;
    private JTabbedPane chatTabs;
    private JList<String> activeClientsList;
    private DefaultListModel<String> clientsListModel;
    private List<String> activeClients;

    private static final Logger logger = LoggerConfig.getLogger(ChatsPanel.class);

    public ChatsPanel() {
        setBackground(new Color(74, 138, 186));
        setForeground(new Color(0, 0, 0));
        setLayout(null);

        activeClients = new ArrayList<>();
        initializeComponents();
        loadActiveClients();
    }

    private void initializeComponents() {
        JLabel titleLabel = new JLabel("Chat sa klijentima");
        titleLabel.setForeground(new Color(204, 204, 204));
        titleLabel.setFont(new Font("Constantia", Font.BOLD, 16));
        titleLabel.setBounds(30, 10, 200, 25);
        add(titleLabel);

        JLabel directChatLabel = new JLabel("Direktni chat:");
        directChatLabel.setForeground(new Color(204, 204, 204));
        directChatLabel.setFont(new Font("Constantia", Font.BOLD, 14));
        directChatLabel.setBounds(30, 45, 120, 20);
        add(directChatLabel);

        clientField = new JTextField();
        clientField.setFont(new Font("Constantia", Font.PLAIN, 12));
        clientField.setBounds(30, 70, 167, 25);
        add(clientField);

        JButton startChatBtn = new JButton("Pokreni chat");
        startChatBtn.setFont(new Font("Constantia", Font.PLAIN, 12));
        startChatBtn.setForeground(new Color(255, 255, 255));
        startChatBtn.setBackground(new Color(8, 100, 168));
        startChatBtn.setBounds(30, 100, 120, 25);
        add(startChatBtn);
        
        JLabel activeClientsLabel = new JLabel("Aktivni klijenti:");
        activeClientsLabel.setForeground(new Color(204, 204, 204));
        activeClientsLabel.setFont(new Font("Constantia", Font.BOLD, 14));
        activeClientsLabel.setBounds(30, 140, 120, 20);
        add(activeClientsLabel);

        clientsListModel = new DefaultListModel<>();
        activeClientsList = new JList<>(clientsListModel);
        activeClientsList.setFont(new Font("Constantia", Font.PLAIN, 12));
        activeClientsList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        activeClientsList.setBackground(new Color(240, 240, 240));

        JScrollPane clientsScrollPane = new JScrollPane(activeClientsList);
        clientsScrollPane.setBounds(30, 165, 167, 100);
        add(clientsScrollPane);

        JButton openClientChatBtn = new JButton("Otvori chat");
        openClientChatBtn.setFont(new Font("Constantia", Font.PLAIN, 12));
        openClientChatBtn.setForeground(new Color(255, 255, 255));
        openClientChatBtn.setBackground(new Color(8, 100, 168));
        openClientChatBtn.setBounds(30, 275, 120, 25);
        add(openClientChatBtn);

        JButton refreshBtn = new JButton("Osvježi");
        refreshBtn.setFont(new Font("Constantia", Font.PLAIN, 12));
        refreshBtn.setForeground(new Color(255, 255, 255));
        refreshBtn.setBackground(new Color(8, 100, 168));
        refreshBtn.setBounds(30, 310, 120, 25);
        add(refreshBtn);

        chatTabs = new JTabbedPane();
        chatTabs.setBounds(220, 30, 400, 300);
        chatTabs.setBackground(new Color(240, 240, 240));
        add(chatTabs);

        startChatBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String clientName = clientField.getText().trim();
                if (!clientName.isEmpty()) {
                    logger.info("Started chat with client:" + clientName);
                    ChatPanel chatPanel = new ChatPanel("serviser", clientName);
                    chatTabs.addTab("Klijent: " + clientName, chatPanel);
                    chatTabs.setSelectedComponent(chatPanel);
                    clientField.setText("");
                } else {
                    JOptionPane.showMessageDialog(ChatsPanel.this, 
                        "Molimo unesite korisničko ime klijenta.", 
                        "Greška", JOptionPane.WARNING_MESSAGE);
                }
            }
        });

        openClientChatBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String selectedClient = activeClientsList.getSelectedValue();
                if (selectedClient != null) {
                    logger.info("Started chat with active client:" + selectedClient);
                    ChatPanel chatPanel = new ChatPanel("serviser", selectedClient);
                    chatTabs.addTab("Klijent: " + selectedClient, chatPanel);
                    chatTabs.setSelectedComponent(chatPanel);
                } else {
                    JOptionPane.showMessageDialog(ChatsPanel.this, 
                        "Molimo odaberite klijenta iz liste.", 
                        "Greška", JOptionPane.WARNING_MESSAGE);
                }
            }
        });

        refreshBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                loadActiveClients();
            }
        });

    }

    private void loadActiveClients() {
        /*SwingUtilities.invokeLater(() -> {
            clientsListModel.clear();
            activeClients.clear();
            
            String[] testClients = {"marko123", "ana456", "petar789"};
            for (String client : testClients) {
                activeClients.add(client);
                clientsListModel.addElement(client);
            }
            
            logger.info("Učitano " + activeClients.size() + " aktivnih klijenta");
        });*/
    }
}