package rest;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.json.JSONArray;
import org.json.JSONObject;

import model.Appointment;
import model.ServiceHistoryItem;
import model.ServiceType;
import model.Status;
import model.User;
import util.LoggerConfig;

public class Client {

    private static final Logger logger = LoggerConfig.getLogger(Client.class);

	public static boolean addRequestOnServer(User user) {
		try {
			RequestRESTService.addRequest(user);
			return true;
		} catch(Exception e) {
			logger.log(Level.WARNING,e.fillInStackTrace().toString());
			return false;
		}
	}
	
	public static User login(String username, String password) {
	    try {
	        return UserRESTService.login(username, password);
	    } catch (Exception e) {
			logger.log(Level.WARNING,e.fillInStackTrace().toString());
	        return null;
	    }
	}

	public static boolean addAppointment(Appointment appointment, String username) {
        try {
            AppointmentRESTService.addAppointment(appointment, username);
            logger.log(Level.INFO, "Successfully added appointment for user: " + username);
            return true;
        } catch(Exception e) {
            logger.log(Level.WARNING, "Error adding appointment: " + e.getMessage());
            return false;
        }
    }


	public static List<ServiceHistoryItem> getServiceHistory(String username) {
	    List<ServiceHistoryItem> historyList = new ArrayList<>();
	    try {
	        String jsonResponse = AppointmentRESTService.getHistory(username);
	        JSONArray array = new JSONArray(jsonResponse);

	        for(int i = 0; i < array.length(); i++) {
	            JSONObject obj = array.getJSONObject(i);
	            
	            JSONObject appointmentObj = obj.getJSONObject("appointment");
	            
	            String user = appointmentObj.getString("from");
	            String date = appointmentObj.getString("date");
	            String time = appointmentObj.getString("time");
	            ServiceType serviceType = ServiceType.valueOf(appointmentObj.getString("type"));

	            Appointment appointment = new Appointment(user, date, time, serviceType);

	            Status status = Status.valueOf(obj.getString("status"));
	            String description = obj.optString("description", "");

	            historyList.add(new ServiceHistoryItem(appointment, status, description));
	        }

	        logger.log(Level.INFO, "Successfully loaded service history for user: " + username);
	    } catch(Exception e) {
	        logger.log(Level.WARNING, "Error loading service history: " + e.getMessage());
	    }
	    return historyList;
	}
    
	
}
