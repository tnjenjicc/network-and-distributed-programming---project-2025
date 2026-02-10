package service;

import java.io.*;
import java.security.KeyStore;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManagerFactory;
import gui.panels.MulticastChatPanel;
import util.ConfigLoader;
import util.LoggerConfig;

public class MulticastChatService extends Thread {
    private static int port;
    private static String host;
    private static String keyStorePath;
    private static String keyStorePassword;

    private BufferedReader br;
    private PrintWriter pw;
    private SSLSocket socket;
    private MulticastChatPanel chatPanel;

    private static final Logger logger = LoggerConfig.getLogger(MulticastChatService.class);
    
    static {
        try {
            port = Integer.parseInt(ConfigLoader.getProperty("CHAT_PORT"));
            keyStorePath = ConfigLoader.getProperty("KEY_STORE_PATH");
            keyStorePassword = ConfigLoader.getProperty("KEY_STORE_PASSWORD");
            host = ConfigLoader.getProperty("CHAT_HOST");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public MulticastChatService(MulticastChatPanel chatPanel) {
        setDaemon(true);
        this.chatPanel = chatPanel;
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
            joinGroup();
            
            while (true) {
                getGroupMessages();
                sleep(1000);
            }
        } catch (Exception e) {
            logger.log(Level.WARNING, e.fillInStackTrace().toString());
        }
    }

    public void joinGroup() {
        try {
            createConnection();
            
            pw.println("JOIN_GROUP");
            pw.println(chatPanel.getGroupName());
            pw.println(chatPanel.getSender());
            
            String response = br.readLine();
            if ("OK".equals(response)) {
                logger.info("Successfully joined group: " + chatPanel.getGroupName());
            }
            
            closeConnection();
        } catch (Exception e) {
            logger.log(Level.WARNING, "Error joining group: " + e.getMessage(), e);
        }
    }

    public void leaveGroup() {
        try {
            createConnection();
            
            pw.println("LEAVE_GROUP");
            pw.println(chatPanel.getGroupName());
            pw.println(chatPanel.getSender());
            
            br.readLine();
            closeConnection();
            
            logger.info("Abandoned group: " + chatPanel.getGroupName());
        } catch (Exception e) {
            logger.log(Level.WARNING, "Error leaving group: " + e.getMessage(), e);
        }
    }

    public void sendMulticastMessage(String message) {
        try {
            createConnection();

            pw.println("SEND_MULTICAST");
            pw.println(chatPanel.getGroupName());
            pw.println(chatPanel.getSender() + "::" + message);

            br.readLine();
            closeConnection();
        } catch (Exception e) {
            logger.log(Level.WARNING, "Error sending multicast message: " + e.getMessage(), e);
        }
    }

    public void getGroupMessages() {
        try {
            createConnection();

            pw.println("GET_MULTICAST");
            pw.println(chatPanel.getGroupName());
            pw.println(chatPanel.getSender());

            String content = br.readLine();
            String usersList = br.readLine();

            chatPanel.refresh(content, usersList);
            closeConnection();

        } catch (Exception e) {
            logger.log(Level.WARNING, "Error retrieving messages: " + e.getMessage(), e);
        }
    }

    public void closeConnection() {
        try {
            if (pw != null) {
                pw.println("END");
                pw.flush();
            }
            if (br != null) {
                br.readLine();
                br.close();
            }
            if (pw != null) {
                pw.close();
            }
            if (socket != null) {
                socket.close();
            }
        } catch (Exception e) {
            logger.log(Level.WARNING, "Error closing connection: " + e.getMessage(), e);
        }
    }
}