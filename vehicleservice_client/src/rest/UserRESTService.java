package rest;

import java.io.IOException;
import java.net.HttpURLConnection;

import org.json.JSONObject;

import model.User;
import model.Vehicle;

public class UserRESTService extends RESTService {


    public static User login(String username, String password) throws IOException {
        HttpURLConnection conn = createConnection("login", "POST");
        JSONObject credentials = new JSONObject();
        credentials.put("username", username);
        credentials.put("password", password);
        sendJsonPayload(conn, credentials.toString());

        String response = getResponse(conn);
        JSONObject jsonResponse = new JSONObject(response);
        
        User user = new User();
        user.setUsername(jsonResponse.getString("username"));
        user.setPassword(jsonResponse.getString("password"));
        user.setFirstName(jsonResponse.getString("firstName"));
        user.setLastName(jsonResponse.getString("lastName"));
        user.setAddress(jsonResponse.getString("address"));
        user.setPhoneNumber(jsonResponse.getString("phoneNumber"));
        user.setEmail(jsonResponse.getString("email"));
        
        if (jsonResponse.has("vehicle") && !jsonResponse.isNull("vehicle")) {
            JSONObject vehicleJson = jsonResponse.getJSONObject("vehicle");
            Vehicle vehicle = createVehicleFromJson(vehicleJson);
            user.setVehicle(vehicle);
        }

        return user;
    }
    
    private static Vehicle createVehicleFromJson(JSONObject vehicleJson) {
        Vehicle vehicle = new Vehicle();

        if (vehicleJson.has("brand")) {
            vehicle.setBrand(vehicleJson.getString("brand"));
        }

        if (vehicleJson.has("model")) {
            vehicle.setModel(vehicleJson.getString("model"));
        }

        if (vehicleJson.has("yearOfManufacture")) {
            vehicle.setYearOfManufacture(vehicleJson.getInt("yearOfManufacture"));
        }

        if (vehicleJson.has("chassisNumber")) {
            vehicle.setChassisNumber(vehicleJson.getString("chassisNumber"));
        }

        if (vehicleJson.has("registrationNumber")) {
            vehicle.setRegistrationNumber(vehicleJson.getString("registrationNumber"));
        }

        if (vehicleJson.has("fuelType")) {
            vehicle.setFuelType(vehicleJson.getString("fuelType"));
        }

        if (vehicleJson.has("mileage")) {
            vehicle.setMileage(vehicleJson.getInt("mileage"));
        }

        if (vehicleJson.has("dateOfLastService") && !vehicleJson.isNull("dateOfLastService")) {
            vehicle.setDateOfLastService(vehicleJson.getString("dateOfLastService"));
        }

        return vehicle;
    }

}
