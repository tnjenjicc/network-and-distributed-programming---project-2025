package mq;

import java.io.IOException;
import java.util.LinkedList;
import java.util.Queue;
import java.util.logging.Logger;

import com.rabbitmq.client.AMQP;
import com.rabbitmq.client.BuiltinExchangeType;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.Consumer;
import com.rabbitmq.client.DefaultConsumer;
import com.rabbitmq.client.Envelope;

import client.Client;
import model.Order;
import util.ConfigLoader;
import util.LoggerConfig;

public class RouterReceiver {

	private static String EXCHANGE_NAME;
	public static Queue<Order> ordersList = new LinkedList<>();
    private static final Logger logger = LoggerConfig.getLogger(RouterReceiver.class);

	
	static {
        try {
        	EXCHANGE_NAME = ConfigLoader.getProperty("RABBITMQ_EXCHANGE_NAME");

        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Unable to load properties. Exiting...");
            System.exit(0);
        }
    }

	public static void getOrderFromVehicleServer(Client supplier) throws Exception {
        logger.info("Starting order receiver for supplier: " + supplier.getUsername());
        
		Connection connection = ConnectionFactoryUtil.createConnection();
		Channel channel = connection.createChannel();

		channel.exchangeDeclare(EXCHANGE_NAME, BuiltinExchangeType.DIRECT);
		String queueName = channel.queueDeclare().getQueue();

		channel.queueBind(queueName, EXCHANGE_NAME, supplier.getUsername());

		Consumer consumer = new DefaultConsumer(channel) {
			@Override
			public void handleDelivery(String consumerTag, Envelope envelope, AMQP.BasicProperties properties,
					byte[] body) throws IOException {
				String message = new String(body, "UTF-8");
				String[] orders = message.split("###");
				
				for(String order : orders) {
					if(!order.equals("")) {
						String[] orderDetails = order.split("%%%");
						Order newOrder = new Order(orderDetails[0], orderDetails[1], Double.parseDouble(orderDetails[2]), Integer.parseInt(orderDetails[3]));
					        
					    if (!ordersList.contains(newOrder)) {
					    	ordersList.add(newOrder);
					    }
				}

			}}
		};
		channel.basicConsume(queueName, true, consumer);

	}
}

