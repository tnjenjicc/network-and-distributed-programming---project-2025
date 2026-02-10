package service;

import java.io.BufferedReader;
import java.io.PrintWriter;
import java.security.KeyStore;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManagerFactory;
import gui.panels.ChatPanel;
import util.ConfigLoader;
import util.LoggerConfig;

public class ChatService extends Thread{
    private static int port;
    private static String host;
    private static String keyStorePath;
    private static String keyStorePassword;
    
	private BufferedReader br;
	private PrintWriter pw;
    private SSLSocket socket;
    private ChatPanel chat;

    
    private static final Logger logger = LoggerConfig.getLogger(ChatService.class);
	static {
		 try {
				port = Integer.parseInt(ConfigLoader.getProperty("CHAT_PORT"));
				keyStorePath=ConfigLoader.getProperty("KEY_STORE_PATH");
				keyStorePassword=ConfigLoader.getProperty("KEY_STORE_PASSWORD");
				host=ConfigLoader.getProperty("CHAT_HOST");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	public ChatService(ChatPanel chat){
		setDaemon(true);
		this.chat = chat;
		start();
	}
	

    private SSLContext createSSLContext() throws Exception {
        System.setProperty("javax.net.ssl.trustStore", keyStorePath);
        System.setProperty("javax.net.ssl.trustStorePassword", keyStorePassword);
        
        SSLContext sslContext = SSLContext.getInstance("TLS");
        TrustManagerFactory tmf = TrustManagerFactory.getInstance("SunX509");
        KeyStore ks = KeyStore.getInstance("JKS");
        ks.load(new FileInputStream(keyStorePath), keyStorePassword.toCharArray());
        tmf.init(ks);
        sslContext.init(null, tmf.getTrustManagers(), null);
        
        return sslContext;
    }
    
    private void createConnection() throws Exception {
        SSLContext sslContext = createSSLContext();
        SSLSocketFactory sf = sslContext.getSocketFactory();
        
        socket = (SSLSocket) sf.createSocket(host, port);
        br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        pw = new PrintWriter(new BufferedWriter(new OutputStreamWriter(socket.getOutputStream())), true);
    }
	@Override
	public void run() {
		try {
			while(true) {
				getMessages();
				sleep(1000);
			}
			
		} catch (Exception e) {
			logger.log(Level.WARNING,e.fillInStackTrace().toString());
		} 
	}
	
	public void sendMessage(String message) {
		try {
			createConnection();
			
			pw.println("SEND");
			pw.flush();
			pw.println(chat.getReciever());
			pw.flush();
	        pw.println(message); 
	        pw.flush();
	        
	        br.readLine();
	        
	        closeConnection();
		} catch (Exception e) {
			logger.log(Level.WARNING, "Error sending message: " + e.getMessage(), e);
		}
    }
    public void getMessages() {
    	try {
    		createConnection();
    		
    		pw.println("GET");
    		pw.println(chat.getReciever());
    		pw.println(chat.getSender());
    		
    		String content = br.readLine();
    		
    		chat.refresh(content);
    		
    		closeConnection();
    	
    	} catch (Exception e) {
        	logger.log(Level.WARNING, "Error retrieving message: " + e.getMessage(), e);
		}
    }
    public void closeConnection() {
        try {
        	pw.println("END");
        	pw.flush();
        	
        	br.readLine();
        	
        	br.close();
        	pw.close();
            socket.close();
        } catch (Exception e) {
        	logger.log(Level.WARNING, "Error closing connections: " + e.getMessage(), e);
        }
    }
    
    
    
}
