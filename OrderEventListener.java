package com.bookverse.user_service;

import com.rabbitmq.client.*;

public class OrderEventListener {
    private final static String EXCHANGE_NAME = "order_events";
    // Senin CloudAMQP URL'n
    private final static String CLOUD_AMQP_URL = "amqps://esedhfil:cMk9O68n6tm-WXAmzWKiIz0_G_sHI6Rm@cow.rmq2.cloudamqp.com/esedhfil";

    public static void main(String[] argv) throws Exception {
        ConnectionFactory factory = new ConnectionFactory();
        
        try {
            // Bulut adresine bağlanıyoruz
            factory.setUri(CLOUD_AMQP_URL);
            
            Connection connection = factory.newConnection();
            Channel channel = connection.createChannel();

            channel.exchangeDeclare(EXCHANGE_NAME, "topic");
            String queueName = channel.queueDeclare().getQueue();
            channel.queueBind(queueName, EXCHANGE_NAME, "order.created");

            System.out.println(" [*] Bulut üzerinden 'order.created' olayları bekleniyor. Çıkmak için CTRL+C");

            DeliverCallback deliverCallback = (consumerTag, delivery) -> {
                String message = new String(delivery.getBody(), "UTF-8");
                System.out.println(" [x] Buluttan Olay Alındı: '" + 
                    delivery.getEnvelope().getRoutingKey() + "':'" + message + "'");
                System.out.println("==> Kullanıcıya bildirim gönderiliyor...");
            };

            channel.basicConsume(queueName, true, deliverCallback, consumerTag -> { });
            
        } catch (Exception e) {
            System.err.println("!!! Bulut Dinleme Hatası: " + e.getMessage());
            e.printStackTrace();
        }
    }
}