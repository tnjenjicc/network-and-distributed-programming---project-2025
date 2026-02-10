package bookkeepingservice;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

import java.util.logging.Level;
import java.util.logging.Logger;
import com.google.gson.Gson;

import model.Receipt;
import util.ConfigLoader;
import util.LoggerConfig;

public class BookkeepingServiceServer implements BookkeepingServiceInterface {
	
    private static final Logger logger = LoggerConfig.getLogger(BookkeepingServiceServer.class);
    private static final String JSON_RECEIPT_DIR = "." + File.separator + "json-receipt";
	private static int registryPort;
    
	static {
		 try {
			registryPort = Integer.parseInt(ConfigLoader.getProperty("REGISTRY_PORT"));
			
            File receiptDir = new File(JSON_RECEIPT_DIR);
            if (!receiptDir.exists()) {
                receiptDir.mkdirs();
            }
		} catch (Exception e) {
			logger.log(Level.SEVERE, "Initialization error", e);
		}
	}
	
	
 

	@Override
	public void saveReceipt(Receipt receipt) throws RemoteException {
		logger.info("Saving receipt: " + receipt);
		try {
			Gson gson = new Gson();
            String filename = JSON_RECEIPT_DIR + File.separator + System.currentTimeMillis() + ".json";
            
            PrintWriter out = new PrintWriter(new FileWriter(filename));
			String jsonReceipt = gson.toJson(receipt);
	        out.println(jsonReceipt); 
			out.close();
            logger.info("Receipt saved to file: " + filename);
		} catch (Exception e) {
			logger.log(Level.SEVERE, "Failed to save receipt", e);
		}
		
	}
	
	public static void main(String args[]) {
		try {
			BookkeepingServiceServer bss = new BookkeepingServiceServer();
			BookkeepingServiceInterface bsi = (BookkeepingServiceInterface) UnicastRemoteObject.exportObject(bss, 0);
			
			Registry registry = LocateRegistry.createRegistry(registryPort);
			registry.rebind("BookkeepingService", bsi);
			logger.info("BookkeepingService bound to registry on port 1099");
		} catch(Exception e) {
			logger.log(Level.SEVERE, "Error starting BookkeepingServiceServer", e);
			e.printStackTrace();
		}
	}

}


