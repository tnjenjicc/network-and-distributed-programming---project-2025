package mq;

import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

import com.rabbitmq.client.BuiltinExchangeType;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;

import gui.ServerFrame;
import model.Offer;
import util.ConfigLoader;
import util.LoggerConfig;


public class RouterSender {

    private static final Logger logger = LoggerConfig.getLogger(RouterSender.class);
    private static final String EXCHANGE_NAME = ConfigLoader.getProperty("RABBITMQ_EXCHANGE_NAME");
	

	public static void sendOrderToSupplier() throws Exception {
		Connection connection = ConnectionFactoryUtil.createConnection();
		Channel channel = connection.createChannel();

		channel.exchangeDeclare(EXCHANGE_NAME, BuiltinExchangeType.DIRECT);

		for (Map.Entry<String, List<Offer>> entry : ServerFrame.offers.entrySet()) {
            String supplier = entry.getKey();
            List<Offer> offerList = entry.getValue();
            String message="";
            for (Offer offer : offerList) {
                message=message.concat(offer.getNumber() + "%%%" + 
                						offer.getName() + "%%%" + 
                						offer.getPrice() + "%%%" +  
                						offer.getQuantity() + "###");
            }
            
			channel.basicPublish(EXCHANGE_NAME, supplier, null, message.getBytes("UTF-8"));
			logger.info("Sent order to supplier: " + supplier);
		}
		ServerFrame.offers.clear();
	}
}
