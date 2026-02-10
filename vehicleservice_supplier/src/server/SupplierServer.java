package server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.logging.Level;
import java.util.logging.Logger;

import services.PartsService;
import util.ConfigLoader;
import util.LoggerConfig;


public class SupplierServer {

	private static int port;
    private static boolean isActive = true;
    private static Logger logger = LoggerConfig.getLogger(SupplierServer.class);

	static {
        try {
            port = Integer.parseInt(ConfigLoader.getProperty("SERVER_PORT"));
        } catch (Exception e) {
            System.err.println("Failed to initialize server: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
   
    
    public static void main(String[] args) {
        logger.info("Starting supplier server...");
        PartsService.loadPartsFromLink();
        
        logger.info("Loaded " + PartsService.parts.size() + " parts");
    	 try (ServerSocket ss = new ServerSocket(port)) {
    		 logger.info("Supplier server started on port " + port);


             while (isActive) {
                 Socket sock = ss.accept();
                 new ServerThread(sock);
             }
         } catch (IOException e) {
        	 logger.log(Level.SEVERE, "Could not start server on port " + port, e);
         }
    }

}
