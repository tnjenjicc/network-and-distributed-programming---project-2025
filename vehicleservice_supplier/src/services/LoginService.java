package services;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import util.LoggerConfig;

public class LoginService {
	private static final String SUPPLIERS = "."+ File.separator + "resources" + File.separator + "suppliers.txt";
    private static final Logger logger = LoggerConfig.getLogger(LoginService.class);

	
    public static synchronized boolean checkLogin(String username) {
        try {
            if (username == null || username.isEmpty()) {
                logger.warning("Empty username provided");
                return false;
            }
            
            List<String> users = Files.readAllLines(Paths.get(SUPPLIERS));
            return users.contains(username);
        } catch(IOException ex) {
            logger.log(Level.SEVERE, "Error reading user file: " + SUPPLIERS, ex);
        }
        return false;
    }
}
