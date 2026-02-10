package gui.panels;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import service.MulticastChatService;
import util.LoggerConfig;
import java.util.logging.Logger;

public class MulticastChatPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private JTextArea inputMessage;
    private JTextArea chat;
    private JList<String> usersList;
    private DefaultListModel<String> usersListModel;
    private MulticastChatService service;
    private String groupName;
    private String sender;
    
    private static final Logger logger = LoggerConfig.getLogger(MulticastChatPanel.class);

    public MulticastChatPanel(String sender, String groupName) {
        this.groupName = groupName;
        this.sender = sender;
        this.service = new MulticastChatService(this);
        
        setBackground(new Color(102, 153, 204));
        setLayout(null);
        setPreferredSize(new java.awt.Dimension(400, 300));

        JLabel groupLabel = new JLabel("Grupa: " + groupName);
        groupLabel.setForeground(new Color(240, 240, 240));
        groupLabel.setFont(new Font("Constantia", Font.BOLD | Font.ITALIC, 14));
        groupLabel.setBounds(10, 10, 200, 23);
        add(groupLabel);

        JLabel usersLabel = new JLabel("Članovi:");
        usersLabel.setForeground(new Color(240, 240, 240));
        usersLabel.setFont(new Font("Constantia", Font.BOLD, 11));
        usersLabel.setBounds(300, 35, 60, 15);
        add(usersLabel);

        usersListModel = new DefaultListModel<>();
        usersList = new JList<>(usersListModel);
        usersList.setFont(new Font("Constantia", Font.PLAIN, 10));
        usersList.setBackground(new Color(240, 240, 240));
        
        JScrollPane usersScrollPane = new JScrollPane(usersList);
        usersScrollPane.setBounds(300, 50, 90, 130);
        add(usersScrollPane);

        JButton leaveButton = new JButton("Napusti");
        leaveButton.setFont(new Font("Constantia", Font.PLAIN, 9));
        leaveButton.setBackground(new Color(153, 102, 102));
        leaveButton.setForeground(new Color(240, 240, 240));
        leaveButton.setBounds(305, 185, 80, 20);
        add(leaveButton);
        
        leaveButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                service.leaveGroup();
                Container parent = getParent();
                parent.remove(MulticastChatPanel.this);
                parent.revalidate();
                parent.repaint();
            }
        });

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(10, 40, 280, 200);
        add(scrollPane);

        chat = new JTextArea();
        chat.setFont(new Font("Constantia", Font.PLAIN, 12));
        chat.setLineWrap(true);
        chat.setWrapStyleWord(true);
        chat.setEditable(false);
        chat.setBackground(new Color(250, 250, 250));
        scrollPane.setViewportView(chat);

        inputMessage = new JTextArea();
        inputMessage.setFont(new Font("Constantia", Font.PLAIN, 12));
        inputMessage.setBounds(10, 240, 210, 40);
        inputMessage.setLineWrap(true);
        inputMessage.setWrapStyleWord(true);
        add(inputMessage);

        JButton sendButton = new JButton("->");
        sendButton.setFont(new Font("Constantia", Font.BOLD, 11));
        sendButton.setBackground(new Color(51, 102, 153));
        sendButton.setForeground(new Color(240, 240, 240));
        sendButton.setBounds(230, 250, 70, 30);
        add(sendButton);
        
        sendButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String input = inputMessage.getText().trim();
                if (!input.equals("")) {
                    service.sendMulticastMessage(input);
                    inputMessage.setText("");
                }
            }
        });
    }

    public void updateChatArea(String message) {
        SwingUtilities.invokeLater(() -> {
            chat.append(message + "\n");
            chat.setCaretPosition(chat.getDocument().getLength());
        });
    }

    public void updateUsersList(String[] users) {
        SwingUtilities.invokeLater(() -> {
            usersListModel.clear();
            for (String user : users) {
                if (!user.trim().isEmpty()) {
                    usersListModel.addElement(user);
                }
            }
        });
    }

    public void refresh(String content, String usersList) {
        SwingUtilities.invokeLater(() -> {
            chat.setText("");
            if (!content.equals("")) {
                String[] messages = content.split("###");
                for (String message : messages) {
                    if (!message.trim().isEmpty()) {
                        String[] parts = message.split("::", 2);
                        if (parts.length >= 2) {
                            chat.append(parts[0] + ": " + parts[1] + "\n");
                        }
                    }
                }
            }
            
            if (!usersList.equals("")) {
                updateUsersList(usersList.split(","));
            }
            chat.setCaretPosition(chat.getDocument().getLength());
        });
    }

    public String getGroupName() {
        return groupName;
    }

    public String getSender() {
        return sender;
    }
}