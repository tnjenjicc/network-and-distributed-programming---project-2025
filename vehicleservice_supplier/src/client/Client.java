package client;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import model.VehiclePart;
import util.ConfigLoader;
import util.LoggerConfig;

public class Client {
	public static Socket socket;
	public static BufferedReader in;
	public static PrintWriter out; 
	private String username;
	public static List<VehiclePart> parts;

    private static Logger logger = LoggerConfig.getLogger(Client.class);
	

    public Client(String username) {
        this.username = username;
        parts = new ArrayList<>();
    }
	
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public void setParts(List<VehiclePart> vp) {
		parts = vp;
	}
	public List<VehiclePart> getParts() {
		return parts;
	}
	
	public static String login(String username) {
		try {
            int port = Integer.parseInt(ConfigLoader.getProperty("CLIENT_PORT"));
            String address = ConfigLoader.getProperty("CLIENT_ADDRESS");
            InetAddress addr = InetAddress.getByName(address);
			
	        socket = new Socket(addr, port);
	        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
	        out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(socket.getOutputStream())), true);
	        out.println("LOGIN#" + username);
	        return in.readLine();
	        
		} catch(Exception e) {
			logger.log(Level.SEVERE, "Login failed for supplier: " + username, e);
		}
	    return "";
	}
	
	public static List<VehiclePart> getAvailableParts() throws IOException {
	        out.println("GET");
	        List<VehiclePart> list = new ArrayList<>();
	        String line="";
	        while (!(line = in.readLine()).equals("done")) {
		        String[] parts = line.split("%%%");
		        if (parts.length == 4) { 
		            try {
		                list.add(new VehiclePart(
		                    parts[0], 
		                    parts[1], 
		                    parts[2],
		                    Double.parseDouble(parts[3]), 
		                    parts[4],
		                    parts[5]
		                ));
		            } catch (IllegalArgumentException e) {
		            	logger.log(Level.WARNING, "Malformed part data received: " + line, e);
		            }
		        } else {
		        	logger.warning("Received malformed part data: " + line);
		        }
	        }
	    return list;
	    }


	public void addPart(VehiclePart part) {
			parts.add(part);
	        logger.info("Part added: " + part);
		}
		
		
	public void sendOfferToServer() {		
			try {;
				int port = Integer.parseInt(ConfigLoader.getProperty("VEHICLESERVICE_SERVER_PORT"));
				String address = ConfigLoader.getProperty("CLIENT_ADDRESS");
				InetAddress addr = InetAddress.getByName(address);

		        socket = new Socket(addr, port);
		        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
		        out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(socket.getOutputStream())), true);
				out.println(username);
				for(VehiclePart part : parts) {
					out.println(part.getNumber() + "%%%" +part.getName() + "%%%" +  part.getPrice());
					logger.info("Sending offer to server: " + part.getName());
				}
				out.println("END");
				logger.info("Offer sent to server.");
				in.close();
				out.close();
				socket.close();
			} catch(Exception e) {
				 logger.log(Level.SEVERE, "Failed to send offer to server", e);
			}	
		}
		
	public void sendPartToServer(String request) {
			try {
				int port = Integer.parseInt(ConfigLoader.getProperty("VEHICLESERVICE_SERVER_PORT"));
				String address = ConfigLoader.getProperty("CLIENT_ADDRESS");
				InetAddress addr = InetAddress.getByName(address);

		        socket = new Socket(addr, port);
		        out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(socket.getOutputStream())), true);
		        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
		        
				VehiclePart vp = new VehiclePart();
				for(VehiclePart part : parts) {
					if(request.equals(part.getName())) {
						vp=part;
					}
				}		
				
				out.println("");
				out.println(vp.toString());
		        out.println("END");
		        logger.info("Part sent to server: " + vp);
		        
		        in.close();
		        out.close();
		        socket.close();
			} catch(Exception e) {
				logger.log(Level.SEVERE, "Failed to send part to server", e);
			}
		}
		
	
	public void loadPartsFromPartsService() {
	    try {
	        services.PartsService.loadPartsFromLinksFile();
	        this.parts = services.PartsService.getAllParts();
	        logger.info("Loaded " + parts.size() + " parts from PartsService");
	    } catch (Exception e) {
	        logger.log(Level.SEVERE, "Failed to load parts from PartsService", e);
	        this.parts = new ArrayList<>();
	    }
	}
}
