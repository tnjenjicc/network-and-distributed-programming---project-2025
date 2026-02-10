package rest;

import org.json.JSONObject;

import model.VehiclePart;

import java.io.IOException;
import java.net.HttpURLConnection;

public class PartRESTService extends RESTService {

    public static void addPart(VehiclePart part) throws IOException {
        HttpURLConnection conn = createConnection("add", "POST", false);
        JSONObject json = new JSONObject(part);
        sendJsonPayload(conn, json.toString());
        if (conn.getResponseCode() != 200) {
            throw new IOException(conn.getResponseMessage());
        }
    }

    public static String getParts() throws IOException {
        HttpURLConnection conn = createConnection("", "GET", false);
        return getResponse(conn);
    }

    public static String deletePart(String title) throws IOException {
        HttpURLConnection conn = createConnection("delete/part/" + title, "DELETE", false);
        return getResponse(conn);
    }
}
