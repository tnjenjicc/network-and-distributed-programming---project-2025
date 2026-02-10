package rest;

import java.io.IOException;
import java.net.HttpURLConnection;

import org.json.JSONObject;

import model.User;
import model.Vehicle;

public class RequestRESTService extends RESTService {

	public static void addRequest(User user) throws IOException {
	    HttpURLConnection conn = createConnection("register", "POST");
	    
	    JSONObject json = new JSONObject();
	    json.put("username", user.getUsername());
	    json.put("password", user.getPassword());
	    json.put("firstName", user.getFirstName());
	    json.put("lastName", user.getLastName());
	    json.put("address", user.getAddress());
	    json.put("phoneNumber", user.getPhoneNumber());
	    json.put("email", user.getEmail());
	    
	    if (user.getVehicle() != null) {
	        JSONObject vehicleJson = new JSONObject();
	        Vehicle vehicle = user.getVehicle();
	        vehicleJson.put("brand", vehicle.getBrand());
	        vehicleJson.put("model", vehicle.getModel());
	        vehicleJson.put("yearOfManufacture", vehicle.getYearOfManufacture());
	        vehicleJson.put("chassisNumber", vehicle.getChassisNumber());
	        vehicleJson.put("registrationNumber", vehicle.getRegistrationNumber());
	        vehicleJson.put("fuelType", vehicle.getFuelType());
	        vehicleJson.put("mileage", vehicle.getMileage());
            vehicleJson.put("dateOfLastService", vehicle.getDateOfLastService());
            		
	        
	        json.put("vehicle", vehicleJson);
	    }
	    
	    sendJsonPayload(conn, json.toString());
	    getResponse(conn);
	}
}
