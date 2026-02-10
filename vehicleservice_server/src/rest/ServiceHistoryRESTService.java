package rest;

import java.io.IOException;
import java.net.HttpURLConnection;

import org.json.JSONObject;

import model.ServiceHistoryItem;

public class ServiceHistoryRESTService extends RESTService {

    public static void addServiceHistoryItem(ServiceHistoryItem historyItem) throws IOException {
        HttpURLConnection conn = createConnection("history", "POST", false);
        JSONObject json = new JSONObject();


        JSONObject appointmentJson = new JSONObject();
        appointmentJson.put("from", historyItem.getAppointment().getFrom());
        
        if (historyItem.getAppointment().getDate() != null) {
            appointmentJson.put("date", historyItem.getAppointment().getDate());
        } else {
            appointmentJson.put("date", System.currentTimeMillis()); 
        }
        
        if (historyItem.getAppointment().getTime() != null) {
            appointmentJson.put("time", historyItem.getAppointment().getTime());
        } else {
            appointmentJson.put("time", System.currentTimeMillis()); 
        }
        
        appointmentJson.put("type", historyItem.getAppointment().getType().toString());

        json.put("appointment", appointmentJson);
        json.put("status", historyItem.getStatus().toString());
        json.put("description", historyItem.getDescription());

        
        sendJsonPayload(conn, json.toString());
        getResponse(conn);
        conn.disconnect();
    }
}