package mq;

import java.io.IOException;
import java.util.concurrent.TimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
import util.ConfigLoader;
import util.LoggerConfig;

public class ConnectionFactoryUtil {

	 
    private static final Logger logger = LoggerConfig.getLogger(ConnectionFactoryUtil.class);
    
	public static Connection createConnection() throws IOException, TimeoutException {

	        try {

	            String host = ConfigLoader.getProperty("RABBITMQ_HOST");
	            String username = ConfigLoader.getProperty("RABBITMQ_USERNAME");
	            String password = ConfigLoader.getProperty("RABBITMQ_PASSWORD");

	            ConnectionFactory factory = new ConnectionFactory();
	            factory.setHost(host);
	            factory.setUsername(username);
	            factory.setPassword(password);


	            logger.info("Creating RabbitMQ connection to host: " + host);
	            return factory.newConnection();

	        } catch (IOException | TimeoutException e) {
				logger.log(Level.SEVERE, "Failed to create RabbitMQ connection", e);
	            throw e;
	        }
	}
	
}
