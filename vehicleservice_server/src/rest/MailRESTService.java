package rest;

import java.io.IOException;
import java.net.HttpURLConnection;

import org.json.JSONObject;

import model.Mail;

public class MailRESTService extends RESTService {

    public static void sendMail(Mail mail) throws IOException {
        HttpURLConnection conn = createConnection("send", "POST", true);
        JSONObject json = new JSONObject(mail);
        sendJsonPayload(conn, json.toString());
        getResponse(conn);
    }
}
