package rest;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;

import util.ConfigLoader;

public class RESTService {

	 private static String BASE_URL;
	 private static String MAIL_URL;; 
	 
	    
	 static {
	        try {
	            BASE_URL = ConfigLoader.getProperty("REST_BASE_URL");
	            MAIL_URL = ConfigLoader.getProperty("MAIL_URL");
	        } catch (Exception e) {
	            e.printStackTrace();
	            System.err.println("Unable to load BASE_URL or MAIL_URL from properties file. Exiting...");
	            System.exit(0);
	        }
	 }
	 
	    protected static HttpURLConnection createConnection(String endpoint, String method, boolean useMailUrl) throws IOException {
	        URL url = new URL((useMailUrl ? MAIL_URL : BASE_URL) + endpoint);
	        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
	        conn.setRequestMethod(method);
	        return conn;
	    }
		

	private static String readAll(Reader rd) throws IOException {
		StringBuilder sb = new StringBuilder();
		int cp;
		while ((cp = rd.read()) != -1) {
			sb.append((char) cp);
		}
		return sb.toString();
	}
	
    protected static String getResponse(HttpURLConnection conn) throws IOException {
        if (conn.getResponseCode() != 200) {
        	conn.disconnect();
            System.out.println(conn.getResponseCode());
            throw new IOException(conn.getResponseMessage());
        }
        try (BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), Charset.forName("UTF-8")))) {
            return readAll(br);
        }
    }
    
    protected static void sendJsonPayload(HttpURLConnection conn, String jsonString) throws IOException {
        conn.setDoOutput(true);
        conn.setRequestProperty("Content-Type", "application/json");
        try (OutputStream out = conn.getOutputStream()) {
            out.write(jsonString.getBytes());
            out.flush();
        }
    }
}
