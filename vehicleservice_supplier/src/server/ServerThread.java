package server;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;

import model.VehiclePart;
import services.LoginService;
import services.PartsService;
import util.LoggerConfig;

public class ServerThread extends Thread {
    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    private static Logger logger = LoggerConfig.getLogger(ServerThread.class);
    
    public ServerThread(Socket socket) {
        this.socket = socket;
        try {
            this.in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            this.out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(socket.getOutputStream())), true);
            logger.info("Client connected: " + socket.getInetAddress() + ":" + socket.getPort());
            start();
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Error initializing streams for client: " + socket.getInetAddress(), e);
            closeConnection();
        }
    }
    
    
    @Override
    public void run() {
        String clientAddress = socket.getInetAddress() + ":" + socket.getPort();
        try {
            boolean loginOK = false;
            boolean isActive = true;

            while (isActive) {
                String request = in.readLine();
                
                if (request == null) {
                    logger.warning("Client disconnected: " + clientAddress);
                    break;
                }
                
                logger.info("Received request: " + request + " from " + clientAddress);
                
                if (request.startsWith("LOGIN#")) {
                    String[] requestParts = request.split("#");
                    if (requestParts.length != 2) {
                        out.println("NOT_OK");
                        logger.warning("Invalid login format from " + clientAddress);
                        continue;
                    }
                    
                    String username = requestParts[1];
                    loginOK = LoginService.checkLogin(username);
                    out.println(loginOK ? "OK" : "NOT_OK");
                    logger.info("Login attempt by " + username + ": " + (loginOK ? "Success" : "Failed"));
                    
                } else if ("END".equals(request)) {
                    isActive = false;
                    logger.info("Client " + clientAddress + " requested to end connection");
                    
                } else if (loginOK && "GET".equals(request)) {
                    logger.info("Sending part list to " + clientAddress);
                    sendPartList();
                    
                } else {
                    logger.warning("Unknown command received from " + clientAddress + ": " + request);
                    out.println("UNKNOWN_COMMAND");
                }
            }
        } catch (IOException e) {
            logger.log(Level.WARNING, "Connection error with client " + clientAddress, e);
        } finally {
            closeConnection();
            logger.info("Client " + clientAddress + " disconnected");
        }
    }
    
    private void sendPartList() {
        for (VehiclePart vp : PartsService.parts) {
            out.println(vp.toString());
        }
        out.println("done");
        logger.info("Sent " + PartsService.parts.size() + " parts to client");
    }
    private void closeConnection() {
        try {
            if (in != null) in.close();
            if (out != null) out.close();
            if (socket != null && !socket.isClosed()) socket.close();
        } catch (IOException e) {
            logger.log(Level.WARNING, "Error closing connection", e);
        }
    }
}
