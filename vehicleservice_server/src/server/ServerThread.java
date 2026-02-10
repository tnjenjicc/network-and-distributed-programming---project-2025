package server;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import model.Offer;
import model.VehiclePart;
import rest.Client;
import util.LoggerConfig;

public class ServerThread extends Thread {

    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;
    private static final Logger logger = LoggerConfig.getLogger(ServerThread.class);

    
    public ServerThread(Socket sock) {
    	this.socket=sock;
        try {
        	in = new BufferedReader(new InputStreamReader(sock.getInputStream()));
        	out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(sock.getOutputStream())), true);
        } catch (IOException e) {
			logger.log(Level.WARNING, "Error initializing I/O streams", e);
        }
        start();
    }
    
    public void run() {
    	try {
    		logger.info("Connection established with supplier: " + socket.getInetAddress().getHostAddress());
    		String request = "";
    		String supplier = in.readLine();
    		System.out.println(supplier);
    		List<Offer> listOfOffers=new ArrayList<>();
    		List<VehiclePart> listOfParts = new ArrayList<>();
    		
    		while(!(request=in.readLine()).equals("END")) {
    			String[] requestParts = request.split("%%%");
    			if(requestParts.length==3) {
    				listOfOffers.add(new Offer(requestParts[0], requestParts[1], Double.parseDouble(requestParts[2])));
    			}
    			else {
    				VehiclePart receivedPart = new VehiclePart(requestParts[0], requestParts[1], requestParts[2], Double.parseDouble(requestParts[3]), requestParts[4], requestParts[5]);
    				System.out.println(receivedPart);
    				Server.parts.add(receivedPart);
    				boolean addedSuccessfully = Client.addPartOnServer(receivedPart);
    				System.out.println(receivedPart);
                    if (addedSuccessfully) {
                    	logger.info("Part added to REST server successfully: " + receivedPart.getName());
                    } else {
                    	 logger.warning("Failed to add part to REST server: " + receivedPart.getName());
                    }
    			}
    		}
    		
    		
    		if(!listOfOffers.isEmpty())
    			Server.offers.put(supplier, listOfOffers);
    		
    		in.close();
    		out.close();
    		socket.close();
    	} catch(Exception e) {
			logger.log(Level.WARNING, "Exception in ServerThread", e);
    	}
    }
	
}
