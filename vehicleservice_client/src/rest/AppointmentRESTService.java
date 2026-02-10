package rest;

import java.io.IOException;
import java.net.HttpURLConnection;

import org.json.JSONObject;

import model.Appointment;

public class AppointmentRESTService extends RESTService {
	
    public static void addAppointment(Appointment appointment, String username) throws IOException {
        HttpURLConnection conn = createConnection("add/appointment", "POST");
        JSONObject json = new JSONObject();
        json.put("from", username);
        json.put("date", appointment.getDate().toString());
        json.put("time", appointment.getTime().toString());
        json.put("type", appointment.getType().toString());
        
        sendJsonPayload(conn, json.toString());
        getResponse(conn);
        conn.disconnect();
    }
    
    public static String getHistory(String username) throws IOException {
        HttpURLConnection conn = createConnection("history/" + username, "GET");
        return getResponse(conn);
    }

}
