package com.bookverse.user_service.messaging;

import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.Channel;
import com.google.gson.Gson;

public class OrderEventPublisher {
    private final static String EXCHANGE_NAME = "order_events";
    // Senin CloudAMQP URL'n
    private final String cloudAmqpUrl = "amqps://esedhfil:cMk9O68n6tm-WXAmzWKiIz0_G_sHI6Rm@cow.rmq2.cloudamqp.com/esedhfil";

    public void publishOrderCreatedEvent(Object order) {
        ConnectionFactory factory = new ConnectionFactory();
        
        try {
            // Bulut adresine bağlanıyoruz
            factory.setUri(cloudAmqpUrl);
            
            try (Connection connection = factory.newConnection();
                 Channel channel = connection.createChannel()) {
                
                channel.exchangeDeclare(EXCHANGE_NAME, "topic");
                String routingKey = "order.created";
                String message = new Gson().toJson(order);
                
                channel.basicPublish(EXCHANGE_NAME, routingKey, null, message.getBytes("UTF-8"));
                System.out.println(" [x] Buluta Gönderildi: '" + routingKey + "':'" + message + "'");
            }
        } catch (Exception e) {
            System.err.println("!!! Bulut Bağlantı Hatası: " + e.getMessage());
            e.printStackTrace();
        }
    }
}