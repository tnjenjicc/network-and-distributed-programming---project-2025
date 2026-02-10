package rest;

import java.io.IOException;
import java.net.HttpURLConnection;

public class UserRESTService extends RESTService {

    public static String getUser() throws IOException {
        HttpURLConnection conn = createConnection("clients", "GET", false);
        return getResponse(conn);
    }

    public static String blockUser(String username) throws IOException {
        HttpURLConnection conn = createConnection("block/" + username, "DELETE", false);
        return getResponse(conn);
    }
}
