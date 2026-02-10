package rest;

import java.io.IOException;
import java.net.HttpURLConnection;

public class AppointmentRESTService extends RESTService {
	
	public static String getAppointment() throws IOException {
	    HttpURLConnection conn = createConnection("appointments", "GET", false);
	    String response = getResponse(conn);
	    System.out.println("Server response: " + response); 
	    return response;
	}

}
