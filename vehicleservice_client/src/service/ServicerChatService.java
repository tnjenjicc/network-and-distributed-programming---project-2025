package service;

import java.io.*;
import java.security.KeyStore;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManagerFactory;
import gui.panels.ServicerChatPanel;
import util.ConfigLoader;
import util.LoggerConfig;

public class ServicerChatService extends Thread {
    private static int port;
    private static String host;
    private static String keyStorePath;
    private static String keyStorePassword;

    private BufferedReader br;
    private PrintWriter pw;
    private SSLSocket socket;
    private ServicerChatPanel chatPanel;

    private static final Logger logger = LoggerConfig.getLogger(ServicerChatService.class);
    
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

    public ServicerChatService(ServicerChatPanel chatPanel) {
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
            while (true) {
                getServicerMessages();
                sleep(2000); 
            }
        } catch (Exception e) {
            logger.log(Level.WARNING, "Error in ServicerChatService thread: " + e.getMessage(), e);
        }
    }

    public void sendServicerMessage(String message) {
        try {
            createConnection();

            pw.println("SEND_TO_SERVICER");
            pw.println(chatPanel.getSender());
            pw.println(message);

            String response = br.readLine();
            if (!"OK".equals(response)) {
                logger.warning("Unexpected server response:" + response);
            }

            closeConnection();
        } catch (Exception e) {
            logger.log(Level.WARNING, "Error sending message to service: " + e.getMessage(), e);
        }
    }

    public void getServicerMessages() {
        try {
            createConnection();

            pw.println("GET_SERVICER_MESSAGES");
            pw.println(chatPanel.getSender());

            String content = br.readLine();
            chatPanel.refresh(content != null ? content : "");

            closeConnection();

        } catch (Exception e) {
            logger.log(Level.WARNING, "Error while retrieving messages from the service:" + e.getMessage(), e);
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
            logger.log(Level.WARNING, "Error closing connection:" + e.getMessage(), e);
        }
    }
}