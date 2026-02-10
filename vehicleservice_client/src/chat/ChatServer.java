package chat;

import java.io.IOException;
import java.net.ServerSocket;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLServerSocketFactory;
import javax.net.ssl.SSLSocket;

import util.ConfigLoader;
import util.LoggerConfig;


public class ChatServer {
	
	private static int port;
	private static String keyStorePath;
	private static String keyStorePassword;

    private static final Logger logger = LoggerConfig.getLogger(ChatServer.class);
	static {
		try {
			port = Integer.parseInt(ConfigLoader.getProperty("CHAT_PORT"));
			keyStorePath=ConfigLoader.getProperty("KEY_STORE_PATH");
			keyStorePassword=ConfigLoader.getProperty("KEY_STORE_PASSWORD");
		} catch (Exception e) {
			e.printStackTrace();
			logger.log(Level.SEVERE, "Unable to load properties. Exiting...", e);
			System.exit(0);
		}
	}
	
	public static void main(String[] args) throws IOException{
		System.setProperty("javax.net.ssl.keyStore", keyStorePath);
		System.setProperty("javax.net.ssl.keyStorePassword", keyStorePassword);
		
		SSLServerSocketFactory ssl = (SSLServerSocketFactory) SSLServerSocketFactory.getDefault();
		ServerSocket ss = (ServerSocket) ssl.createServerSocket(port);
		
		while(true) {
			SSLSocket s = (SSLSocket) ss.accept();
			new ChatServerThread(s).start();
		}
	}
	
}

