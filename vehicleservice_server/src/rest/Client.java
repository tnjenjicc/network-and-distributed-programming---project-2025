package rest;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import model.VehiclePart;
import model.Appointment;
import model.Mail;
import model.ServiceHistoryItem;
import model.ServiceType;
import model.User;
import model.Vehicle;
import util.LoggerConfig;

public class Client {

    private static final Logger logger = LoggerConfig.getLogger(Client.class);

	public static List<VehiclePart> getPartsFromServer() {
		List<VehiclePart> listParts = new ArrayList<>();
		try {
			JSONArray array = new JSONArray(PartRESTService.getParts());
			for(int i = 0; i < array.length(); i++) {
				JSONObject obj = array.getJSONObject(i);
				String number = obj.optString("number", "");
	            String name = obj.optString("name", "");
	            String manufacturer = obj.optString("manufacturer", "");
	            double price = obj.optDouble("price", 0.0);
	            String description = obj.optString("description", "");
	            String imageUrl = obj.optString("imageUrl", "");
	            
	            listParts.add(new VehiclePart(number, name, manufacturer, price, description, imageUrl));
	       }
		} catch(IOException e) {
            logger.log(Level.WARNING, "Error downloading parts from server: " + e.getMessage());

		}
		return listParts;
	}
	
	public static boolean addPartOnServer(VehiclePart part) {
		try {
			PartRESTService.addPart(part);
			return true;
		} catch(Exception e) {
			  logger.log(Level.WARNING, "Error adding part to server: " + e.getMessage());
	          return false;
		}
		 
	}
	
	public static boolean deletePartFromServer(String title) {
	    try {
	        String response = PartRESTService.deletePart(title);
	        if (response != null && !response.isEmpty()) {
	            return true;
	        } else {
	            return false;
	        }
	    } catch (IOException e) {
	    	logger.log(Level.WARNING, "Error deleting part from server: " + e.getMessage());
             return false;
	    }
	}
	
	public static List<User> getRequestsFromServer() {
	    List<User> users = new ArrayList<>();
	    try {
	        JSONArray array = new JSONArray(RequestRESTService.getRequests());
	        for (int i = 0; i < array.length(); i++) {
	            JSONObject obj = array.getJSONObject(i);

	            String username = obj.optString("username", "");
	            String password = obj.optString("password", "");
	            String firstName = obj.optString("firstName", "");
	            String lastName = obj.optString("lastName", "");
	            String address = obj.optString("address", "");
	            String phoneNumber = obj.optString("phoneNumber", ""); 
	            String email = obj.optString("email", "");

	            Vehicle vehicle = null;
	            if (obj.has("vehicle") && !obj.isNull("vehicle")) {
	                JSONObject vehicleJson = obj.getJSONObject("vehicle");
	                vehicle = createVehicleFromJson(vehicleJson); 
	            }

	            User user = new User(username, password, firstName, lastName, address, phoneNumber, email, vehicle);
	            users.add(user);
	        }

	    } catch (IOException e) {
	        logger.log(Level.WARNING, "Error loading requests from server: " + e.getMessage(), e);
	    } catch (JSONException e) {
	        logger.log(Level.WARNING, "Invalid JSON format: " + e.getMessage(), e);
	    }

	    return users;
	}


	
	 public static boolean acceptRequest(String username) {
		 try {
			 String response = RequestRESTService.acceptRequest(username);
			 if (response != null && !response.isEmpty()) {
				 logger.log(Level.INFO, "Request from client" + username + " successfully accepted.");
				 return true;
			 } else {
				 logger.log(Level.WARNING, "Failed to accept request from client " + username + ".");
	                return false;
	         }
	     } catch (IOException e) {
	    	 logger.log(Level.WARNING, "Error while accepting the client's request " + username + ": " + e.getMessage());
	         return false;
	     }
	 }
	 
	 public static boolean delteRequest(String username) {
		    try {
		        String response = RequestRESTService.deleteRequest(username);
		        if (response != null && !response.isEmpty()) {
		            logger.log(Level.INFO, "Request of client " + username + " successfully deleted.");
		            return true;
		        } else {
		            logger.log(Level.WARNING, "Failed to delete request of client " + username + ".");
		            return false;
		        }
		    } catch (IOException e) {
		        logger.log(Level.WARNING, "Error while deleting request of client " + username + ": " + e.getMessage());
		        return false;
		    }
		}

	 public static List<User> getUsersFromServer() {
		    List<User> users = new ArrayList<>();
		    try {
		        JSONArray array = new JSONArray(UserRESTService.getUser());
		        for (int i = 0; i < array.length(); i++) {
		            JSONObject obj = array.getJSONObject(i);
		            
		            String username = obj.getString("username");
		            String password = obj.getString("password");
		            String firstName = obj.getString("firstName");
		            String lastName = obj.getString("lastName");
		            String address = obj.getString("address");
		            String phoneNumber = obj.getString("phoneNumber");
		            String email = obj.getString("email");

		            Vehicle vehicle = null;
		            if (obj.has("vehicle") && !obj.isNull("vehicle")) {
		                JSONObject vehicleJson = obj.getJSONObject("vehicle");
		                vehicle = createVehicleFromJson(vehicleJson);
		            }

		            User user = new User(username, password, firstName, lastName, address, phoneNumber, email, vehicle);
		            users.add(user);
		        }
		    } catch (IOException e) {
		        logger.log(Level.WARNING, "Error while fetching users from the server: " + e.getMessage());
		    }
		    return users;
		}


		public static boolean blockUsers(String username) {
		    try {
		        String response = UserRESTService.blockUser(username);
		        if (response != null && !response.isEmpty()) {
		            logger.log(Level.INFO, "User " + username + " successfully blocked.");
		            return true;
		        } else {
		            logger.log(Level.WARNING, "Failed to block user " + username + ".");
		            return false;
		        }
		    } catch (IOException e) {
		        logger.log(Level.WARNING, "Error while blocking user " + username + ": " + e.getMessage());
		        return false;
		    }
		}


		public static Vehicle createVehicleFromJson(JSONObject json) {
		    String brand = json.optString("brand", "");
		    String model = json.optString("model", "");
		    int yearOfManufacture = json.optInt("yearOfManufacture", 0);
		    String chassisNumber = json.optString("chassisNumber", "");
		    String registrationNumber = json.optString("registrationNumber", "");
		    String fuelType = json.optString("fuelType", "");
		    int mileage = json.optInt("mileage", 0);
		    String lastService = json.optString("dateOfLastService", "");
		    		

		    return new Vehicle(brand, model, yearOfManufacture, chassisNumber,
		                       registrationNumber, fuelType, mileage, lastService);
		}



		public static List<Appointment> getAppointmentsFromServer() {
		    List<Appointment> appointments = new ArrayList<>();
		    try {
		        JSONArray array = new JSONArray(AppointmentRESTService.getAppointment());
		        for (int i = 0; i < array.length(); i++) {
		            JSONObject obj = array.getJSONObject(i);

		            
		            String from = obj.getString("from");
		            String date = obj.getString("date");
		            String time = obj.getString("time");

		            ServiceType type = ServiceType.valueOf(obj.getString("type").toUpperCase());

		            Appointment ap = new Appointment(from, date, time, type);
		            appointments.add(ap);
		        }
		    } catch (IOException e) {
		        logger.log(Level.WARNING, "Error while fetching appointments from the server: " + e.getMessage());
		    }
		    return appointments;
		}
		
		public static boolean sendHistoryItem(ServiceHistoryItem historyItem) {
		    try {
		        ServiceHistoryRESTService.addServiceHistoryItem(historyItem);
		        logger.log(Level.INFO, "Successfully submitted history item for user: " + historyItem.getAppointment().getFrom());
		        return true;
		    } catch(Exception e) {
		        logger.log(Level.WARNING, "Error sending history item: " + e.getMessage());
		        return false;
		    }
		}

		
		public static boolean sendMail(Mail mail) {
			try {
				MailRESTService.sendMail(mail);
				return true; 
			} catch(Exception e) {
				logger.log(Level.WARNING,e.fillInStackTrace().toString());
				return false;
			}
		}
		
}







