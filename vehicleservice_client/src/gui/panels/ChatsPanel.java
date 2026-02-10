package gui.panels;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import model.User;
import util.LoggerConfig;
import java.util.logging.Logger;

public class ChatsPanel extends JPanel {

    private static final long serialVersionUID = 1L;
    private JTextField memberField;
    private JTextField groupField;
    private JTabbedPane chatTabs;

    private static final Logger logger = LoggerConfig.getLogger(ChatsPanel.class);

    public ChatsPanel(User member) {
		setBackground(new Color(74, 138, 186));
        setForeground(new Color(0, 0, 0));
        setLayout(null);

        JLabel titleLabel = new JLabel("Chat opcije");
        titleLabel.setForeground(new Color(204, 204, 204));
        titleLabel.setFont(new Font("Constantia", Font.BOLD, 16));
        titleLabel.setBounds(30, 10, 120, 25);
        add(titleLabel);

        JLabel privateChatLabel = new JLabel("Privatni chat:");
        privateChatLabel.setForeground(new Color(204, 204, 204));
        privateChatLabel.setFont(new Font("Constantia", Font.BOLD, 14));
        privateChatLabel.setBounds(30, 45, 120, 20);
        add(privateChatLabel);

        memberField = new JTextField();
        memberField.setFont(new Font("Constantia", Font.PLAIN, 12));
        memberField.setBounds(30, 70, 167, 25);
        add(memberField);

        JButton startPrivateChatBtn = new JButton("Privatni chat");
        startPrivateChatBtn.setFont(new Font("Constantia", Font.PLAIN, 12));
        startPrivateChatBtn.setForeground(new Color(255, 255, 255));
        startPrivateChatBtn.setBackground(new Color(8, 100, 168));
        startPrivateChatBtn.setBounds(30, 100, 120, 25);
        add(startPrivateChatBtn);

        JLabel groupChatLabel = new JLabel("Grupa chat:");
        groupChatLabel.setForeground(new Color(204, 204, 204));
        groupChatLabel.setFont(new Font("Constantia", Font.BOLD, 14));
        groupChatLabel.setBounds(30, 140, 120, 20);
        add(groupChatLabel);

        groupField = new JTextField();
        groupField.setFont(new Font("Constantia", Font.PLAIN, 12));
        groupField.setBounds(30, 165, 167, 25);
        add(groupField);

        JButton joinGroupBtn = new JButton("Pridruži se grupi");
        joinGroupBtn.setFont(new Font("Constantia", Font.PLAIN, 12));
        joinGroupBtn.setForeground(new Color(255, 255, 255));
        joinGroupBtn.setBackground(new Color(8, 100, 168));
        joinGroupBtn.setBounds(30, 195, 120, 25);
        add(joinGroupBtn);

        JButton servicerChatBtn = new JButton("Chat sa serviserom");
        servicerChatBtn.setFont(new Font("Constantia", Font.PLAIN, 12));
        servicerChatBtn.setForeground(new Color(255, 255, 255));
        servicerChatBtn.setBackground(new Color(8, 100, 168));
        servicerChatBtn.setBounds(30, 235, 140, 25);
        add(servicerChatBtn);

        chatTabs = new JTabbedPane();
        chatTabs.setBounds(220, 30, 400, 300);
        chatTabs.setBackground(new Color(240, 240, 240));
        add(chatTabs);

        startPrivateChatBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String username = memberField.getText().trim();
                if (!username.isEmpty() && !username.equals(member.getUsername())) {
                    logger.info("Started private chat with member: " + username);
                    ChatPanel chatPanel = new ChatPanel(member.getUsername(), username);
                    chatTabs.addTab("Chat: " + username, chatPanel);
                    chatTabs.setSelectedComponent(chatPanel);
                    memberField.setText("");
                } else if (username.equals(member.getUsername())) {
                    JOptionPane.showMessageDialog(ChatsPanel.this, 
                        "Ne možete pokrenuti chat sa samim sobom!", 
                        "Greška", JOptionPane.WARNING_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(ChatsPanel.this, 
                        "Molimo unesite korisničko ime.", 
                        "Greška", JOptionPane.WARNING_MESSAGE);
                }
            }
        });

        joinGroupBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String groupName = groupField.getText().trim();
                if (!groupName.isEmpty()) {
                    logger.info("Joining a group: " + groupName);
                    MulticastChatPanel multicastPanel = new MulticastChatPanel(member.getUsername(), groupName);
                    chatTabs.addTab("Grupa: " + groupName, multicastPanel);
                    chatTabs.setSelectedComponent(multicastPanel);
                    groupField.setText("");
                } else {
                    JOptionPane.showMessageDialog(ChatsPanel.this, 
                        "Molimo unesite ime grupe.", 
                        "Greška", JOptionPane.WARNING_MESSAGE);
                }
            }
        });

        servicerChatBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                logger.info("Started chat with service technician");
                ServicerChatPanel servicerPanel = new ServicerChatPanel(member.getUsername());
                chatTabs.addTab("Serviser", servicerPanel);
                chatTabs.setSelectedComponent(servicerPanel);
            }
        });

    }
}