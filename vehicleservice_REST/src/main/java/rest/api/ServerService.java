package rest.api;

import java.beans.XMLDecoder;
import java.beans.XMLEncoder;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

import rest.model.Appointment;
import rest.model.ServiceHistoryItem;
import rest.model.User;
import rest.model.VehiclePart;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;
import rest.util.AppConfigLoader;
import rest.util.LoggerConfig;

public class ServerService {

	public static String instanceName = "vehicleparts";
	public static String requests = "";
	public static String clients = "";
	public static String appointments = "";
	public static String serviceHistory = "";

    private static final Logger logger = LoggerConfig.getLogger(ServerService.class);
	
	static {
		requests = AppConfigLoader.getProperty("REQUESTS");
		clients = AppConfigLoader.getProperty("CLIENTS");
		appointments = AppConfigLoader.getProperty("APPOINTMENTS");
		serviceHistory = AppConfigLoader.getProperty("SERVICEHISTORY");
	}
	
	public boolean addPart(VehiclePart part) {
		JedisPool pool = new JedisPool("localhost");
		try(Jedis jedis = pool.getResource()) {
			jedis.set(instanceName, "OK");
			jedis.hmset(instanceName + "vehicleparts:map:*" + part.getName(), part.toMap());
		}
		pool.close();
		return true;
	}
	
	public List<VehiclePart> getParts() {
		List<VehiclePart> partsList = new ArrayList<>();
		JedisPool pool = new JedisPool("localhost");
		try (Jedis jedis = pool.getResource()){
			jedis.set(instanceName, "OK");
			
			for(String key : jedis.keys(instanceName + "vehicleparts:map:*")) {
				Map<String, String> part = jedis.hgetAll(key);
				partsList.add(VehiclePart.fromMap(part));
			}
		}
		pool.close();
		return partsList;
	}
	
	public boolean deletePart(VehiclePart part)  {
        JedisPool pool = new JedisPool("localhost");
        try(Jedis jedis = pool.getResource()){
            String key = instanceName + "vehicleparts:map:*" + part.getName();
            jedis.del(key);
        }
        pool.close();
        return true;
    }
	
	public boolean createRequest(User user) {
		try {
			List<User> requestsList = this.getRequests();
			requestsList.add(user);
			OutputStream out = new FileOutputStream(requests);
			XMLEncoder enc = new XMLEncoder(out);
			enc.writeObject(requestsList);
			
			enc.close();
			out.close();
			
			return true;
		} catch(Exception e) {
			logger.log(Level.WARNING, "Error creating request: " + e.getMessage());
			return false;
		}
	}
	
    public List<User> getRequests() {
        List<User> requestsList = new ArrayList<User>();
        try {
        	File file = new File(requests);
        	if(file.length() != 0) {
        		InputStream in = new FileInputStream(file);
                XMLDecoder decoder = new XMLDecoder(in);
                requestsList = (List<User>) decoder.readObject();
                decoder.close();
                in.close();
        	}
            
        } catch(Exception e) {
        	logger.log(Level.WARNING, "Error getting requests: " + e.getMessage());
        }
        return requestsList;
    }
    
    public List<User> getUsers() {
    	List<User> usersList = new ArrayList<>();
        try {
        	File file = new File(clients);
        	if(file.length() != 0) {
        		InputStream in = new FileInputStream(file);
                XMLDecoder decoder = new XMLDecoder(in);
                usersList = (List<User>) decoder.readObject();
                decoder.close();
                in.close();
        	}
        } catch(Exception e) {
        	logger.log(Level.WARNING, "Error getting clients: " + e.getMessage());
        }
        return usersList;
    }
    
    public User tryLogin(String username, String password) {
    	try {
    		List<User> users = getUsers();
    		for(User user : users) {
    			if(user.getUsername().equals(username) && user.getPassword().equals(password))
    				return user;
    		}
    	} catch(Exception e) {
    		logger.log(Level.WARNING, "Error while logging in as a user: " + e.getMessage());
    	}
    	return null;
    }
    
    
    public boolean acceptRequest(String username) {
    	User user = null;
    	try {
    		user = deleteRequest(username);
    		if(user != null) {
    			List<User> users = getUsers();
    			users.add(user);
    			
    			OutputStream os = new FileOutputStream(clients);
    			XMLEncoder enc = new XMLEncoder(os);
    			enc.writeObject(users);
    			enc.close();
    			os.close();
    			return true;
    		} else
    			return false;
    		
    	} catch(Exception e) {
    		logger.log(Level.WARNING, "Error accepting request: " + e.getMessage());
    		return false;
    	}
    }
    public User deleteRequest(String username) {
    	User user = null;
    	try {
    		List<User> requestsList = this.getRequests();
    		for(User request : requestsList)
    			if(request.getUsername().equals(username))
    				user = request;
    		requestsList.remove(user);
    		
    		OutputStream os = new FileOutputStream(requests);
    		XMLEncoder enc = new XMLEncoder(os);
    		enc.writeObject(requestsList);
    		
    		enc.close();
    		os.close();
    		
    		return user;
    	} catch(Exception e) {
    		logger.log(Level.WARNING, "Error deleting request: " + e.getMessage());
    		return user;
    	}
    }
    
    public User blockUser(String username) {
    	User user = null;
    	try {
    		List<User> usersList = this.getUsers();
    		for(User u : usersList)
    			if(u.getUsername().equals(username))
    				user = u;
    		usersList.remove(user);
    		
    		OutputStream os = new FileOutputStream(clients);
    		XMLEncoder enc = new XMLEncoder(os);
    		enc.writeObject(usersList);
    		
    		enc.close();
    		os.close();
    		
    		return user;
    	} catch(Exception e) {
    		logger.log(Level.WARNING, "Error blocking client: " + e.getMessage());
    		return user;
    	}
    }
    
    public boolean addAppointment(Appointment appointment) {
        try {
            List<Appointment> appointmentsList = this.getAppointments();
            
            Appointment appointmentCopy = new Appointment();
            appointmentCopy.setFrom(appointment.getFrom());
            appointmentCopy.setType(appointment.getType());
            appointmentCopy.setDate(appointment.getDate());;
            appointmentCopy.setTime(appointment.getTime());;
            
            appointmentsList.add(appointmentCopy);
            
            OutputStream out = new FileOutputStream(appointments);
            XMLEncoder enc = new XMLEncoder(out);
            enc.writeObject(appointmentsList);
            
            enc.close();
            out.close();
            
            logger.log(Level.INFO, "Successfully added appointment for user: " + appointment);
            return true;
        } catch(Exception e) {
            logger.log(Level.WARNING, "Error adding appointment: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    
    public List<Appointment> getAppointments() {
    	List<Appointment> appointmentsList = new ArrayList<Appointment>();
    	try {
    		File file = new File(appointments);
    		if(file.length() != 0) {
    			InputStream in = new FileInputStream(file);
    			XMLDecoder decoder = new XMLDecoder(in);
    			appointmentsList = (List<Appointment>) decoder.readObject();
    			decoder.close();
    			in.close();
    		}
    	} catch(Exception e) {
    		logger.log(Level.WARNING, "Error getting appointments: " + e.getMessage());
    	}
    	return appointmentsList;
    }
    
    public boolean addServiceHistoryItem(ServiceHistoryItem historyItem) {
        try {
            List<ServiceHistoryItem> historyList = this.getServiceHistory();
            historyList.add(historyItem);
            
            OutputStream out = new FileOutputStream(serviceHistory);
            XMLEncoder enc = new XMLEncoder(out);
            enc.writeObject(historyList);
            
            enc.close();
            out.close();
            
            logger.log(Level.INFO, "Successfully added service history item: " + historyItem);
            return true;
        } catch(Exception e) {
            logger.log(Level.WARNING, "Error adding service history item: " + e.getMessage());
            return false;
        }
    }

    public List<ServiceHistoryItem> getServiceHistory() {
        List<ServiceHistoryItem> historyList = new ArrayList<>();
        try {
            File file = new File(serviceHistory);
            if(file.length() != 0) {
                InputStream in = new FileInputStream(file);
                XMLDecoder decoder = new XMLDecoder(in);
                historyList = (List<ServiceHistoryItem>) decoder.readObject();
                decoder.close();
                in.close();
            }
        } catch(Exception e) {
            logger.log(Level.WARNING, "Error getting service history: " + e.getMessage());
        }
        return historyList;
    }

    public List<ServiceHistoryItem> getServiceHistory(String username) {
        List<ServiceHistoryItem> allHistory = getServiceHistory();
        List<ServiceHistoryItem> userHistory = new ArrayList<>();
        
        for(ServiceHistoryItem item : allHistory) {
            if(item.getAppointment().getFrom().equals(username)) {
                userHistory.add(item);
            }
        }
        return userHistory;
    }
    
}