package server;

import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import model.Offer;
import model.VehiclePart;
import util.ConfigLoader;
import util.LoggerConfig;

public class Server extends Thread {

	private static int PORT;
	public static HashMap<String, List<Offer>> offers = new HashMap<>();
	public static List<VehiclePart> parts = new ArrayList<>();
	private static boolean isActive = true;

    private static final Logger logger = LoggerConfig.getLogger(Server.class);
	
    static {
        try {
            PORT = Integer.parseInt(ConfigLoader.getProperty("SERVER_PORT"));
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Unable to load properties. Exiting...");
            System.exit(0);
        }
    }
	
	public void run() {
		try {
			ServerSocket ss = new ServerSocket(PORT);
			while(isActive) {
				Socket sock = ss.accept();
				new ServerThread(sock);
			}
			ss.close();
		} catch(Exception ex) {
			logger.log(Level.WARNING,ex.fillInStackTrace().toString());
		}
	}

}
