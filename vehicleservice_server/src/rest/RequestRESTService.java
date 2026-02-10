package rest;

import java.io.IOException;
import java.net.HttpURLConnection;

public class RequestRESTService extends RESTService {

    public static String getRequests() throws IOException {
        HttpURLConnection conn = createConnection("requests", "GET", false);
        return getResponse(conn);
    }

    public static String acceptRequest(String username) throws IOException {
        HttpURLConnection conn = createConnection("accept/" + username, "POST", false);
        return getResponse(conn);
    }

    public static String deleteRequest(String username) throws IOException {
        HttpURLConnection conn = createConnection("delete/" + username, "DELETE", false);
        return getResponse(conn);
    }
}
