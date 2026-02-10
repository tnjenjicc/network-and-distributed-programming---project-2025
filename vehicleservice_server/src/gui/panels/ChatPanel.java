package gui.panels;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import service.ChatService;

public class ChatPanel extends JPanel {
    private static final long serialVersionUID = 1L;
    private JTextArea inputMessage;
    private JTextArea chat;
    private ChatService service;
    private String sender;
    private String client;
    

    public ChatPanel(String sender, String client) {
        this.sender = sender;
        this.client = client;
        this.service = new ChatService(this);
        
        setBackground(new Color(8, 100, 168));
        setLayout(null);
        setPreferredSize(new java.awt.Dimension(400, 300));

        initializeComponents();
        
        SwingUtilities.invokeLater(() -> {
            chat.append("=== Chat sa klijentom: " + client + " ===\n");
            chat.append("Serviser: Zdravo! Kako vam mogu pomoći?\n\n");
        });
    }

    private void initializeComponents() {
        JLabel headerLabel = new JLabel("Chat sa klijentom: " + client);
        headerLabel.setForeground(new Color(240, 240, 240));
        headerLabel.setFont(new Font("Constantia", Font.BOLD | Font.ITALIC, 16));
        headerLabel.setBounds(10, 10, 300, 25);
        add(headerLabel);

        JLabel statusLabel = new JLabel("● Aktivni chat");
        statusLabel.setForeground(new Color(102, 255, 102));
        statusLabel.setFont(new Font("Constantia", Font.PLAIN, 12));
        statusLabel.setBounds(10, 35, 120, 20);
        add(statusLabel);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(10, 60, 375, 180);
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
        inputMessage.setBounds(10, 250, 290, 35);
        inputMessage.setLineWrap(true);
        inputMessage.setWrapStyleWord(true);
        add(inputMessage);

        JButton sendButton = new JButton("Pošalji");
        sendButton.setFont(new Font("Constantia", Font.BOLD, 11));
        sendButton.setBackground(new Color(74, 138, 186));
        sendButton.setForeground(new Color(240, 240, 240));
        sendButton.setBounds(310, 250, 75, 35);
        add(sendButton);
        
        sendButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String input = inputMessage.getText().trim();
                if (!input.isEmpty()) {
                    service.sendMessageToClient(input);
                    updateChatArea("Serviser: " + input);
                    inputMessage.setText("");
                }
            }
        });

        inputMessage.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                if (evt.getKeyCode() == java.awt.event.KeyEvent.VK_ENTER && !evt.isShiftDown()) {
                    evt.consume();
                    sendButton.doClick();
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

    public void refresh(String content) {
        SwingUtilities.invokeLater(() -> {
            String welcomeText = "=== Chat sa klijentom: " + client + " ===\n" +
                               "Serviser: Zdravo! Kako vam mogu pomoći?\n\n";
            chat.setText(welcomeText);
            
            if (!content.equals("")) {
                String[] messages = content.split("###");
                for (String message : messages) {
                    if (!message.trim().isEmpty()) {
                        String[] parts = message.split("::", 2);
                        if (parts.length >= 2) {
                            String senderName = parts[0];
                            String messageContent = parts[1];
                            
                            if (senderName.equals(client)) {
                                chat.append(client + ": " + messageContent + "\n");
                            } else if (senderName.equals("serviser")) {
                                chat.append("Serviser: " + messageContent + "\n");
                            }
                        }
                    }
                }
            }
            chat.setCaretPosition(chat.getDocument().getLength());
        });
    }

    public String getSender() {
        return sender;
    }

    public String getClient() {
        return client;
    }
}