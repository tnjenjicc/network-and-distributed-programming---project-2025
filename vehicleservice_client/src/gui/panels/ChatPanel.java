package gui.panels;
import javax.swing.JPanel;
import javax.swing.JLabel;
import java.awt.Color;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JTextArea;

import service.ChatService;

import javax.swing.JScrollPane;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class ChatPanel extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextArea inputMessage;
	private JTextArea chat;
	private ChatService service;
	private String reciever;
	private String sender;

	public ChatPanel(String member1, String member2) {
		this.reciever = member2;
		this.sender = member1;
		this.service = new ChatService(this);
		
		setBackground(new Color(8, 100, 168));
		setBounds(250, 30, 380, 300);
		setLayout(null);
		
		JLabel secondMember = new JLabel("Ćaskanje sa: " + member2);
		secondMember.setForeground(new Color(240, 240, 240));
		secondMember.setFont(new Font("Constantia", Font.BOLD | Font.ITALIC, 14));
		secondMember.setBounds(10, 10, 330, 23);
		add(secondMember);
		
		inputMessage = new JTextArea();
		inputMessage.setFont(new Font("Constantia", Font.PLAIN, 14));
		inputMessage.setBounds(10, 240, 290, 30);
		inputMessage.setLineWrap(true); 
		inputMessage.setWrapStyleWord(true); 
		add(inputMessage);
		

		
		JButton sendButton = new JButton("->");
		sendButton.setFont(new Font("Constantia", Font.BOLD, 16));
		sendButton.setBackground(new Color(74, 138, 186));
		sendButton.setForeground(new Color(240, 240, 240));
		sendButton.setBounds(290, 240, 62, 30);
		add(sendButton);
		sendButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String input = inputMessage.getText();
				if(!input.equals("")) {
					String message = member1 + "::" + input;
					service.sendMessage(message);
					updateChatArea(message); 	
					inputMessage.setText("");
				}
			}
		});

		
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 40, 350, 200);
		add(scrollPane);
		
		chat = new JTextArea();
		chat.setFont(new Font("Constantia", Font.PLAIN, 14));
		add(chat);
		chat.setBounds(10, 40, 350, 200);
		chat.setLineWrap(true);
		chat.setWrapStyleWord(true);
		chat.setEditable(false); 
		
		scrollPane.setViewportView(chat);
	}
	
	public void updateChatArea(String message) {
		String[] parts = message.split("::");
		chat.append(parts[0] + " : " + parts[1]  + "\n");
    }
	
	public void refresh(String content) {
		chat.setText("");
		if(!content.equals("")) {
			String[] message = content.split("###");
			for(String s : message) {
				String[] parts = s.split("::");
				chat.append(parts[0] + " : " + parts[1]  + "\n");	
			}
		}
	}

	public String getReciever() {
		return reciever;
	}

	public void setReciever(String reciever) {
		this.reciever = reciever;
	}

	public String getSender() {
		return sender;
	}

	public void setSender(String sender) {
		this.sender = sender;
	}
}