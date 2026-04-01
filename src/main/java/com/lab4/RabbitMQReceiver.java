/** Project: Lab 4 - Systems Integration Pizza Shop
 * Purpose Details: RabbitMQ Receiver - listens on a RabbitMQ queue, receives
 *                  a Pizza JSON message, deserializes it, and prints the object.
 * Course: IST 242
 * Author: Joseph Shiju
 * Date Developed: 2026-03-27
 * Last Date Changed: 2026-03-31
 * Rev: 1.0
 */
package com.lab4;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.rabbitmq.client.*;
/**
 * RabbitMQReceiver listens on the pizza RabbitMQ queue, receives JSON messages,
 * deserializes them back into Pizza objects, and prints their fields to the console.
 */
public class RabbitMQReceiver {
    /** The name of the RabbitMQ queue to listen on. */
    private static final String QUEUE_NAME = "pizza_queue";
    /**
     * Main method - connects to RabbitMQ and waits for incoming Pizza JSON messages.
     *
     * @param args Command-line arguments (not used).
     * @throws Exception If connection or channel setup fails.
     */
    public static void main(String[] args) throws Exception {

        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        channel.queueDeclare(QUEUE_NAME, false, false, false, null);
        System.out.println("[*] Waiting for Pizza messages on queue: " + QUEUE_NAME);
        System.out.println("[*] Press CTRL+C to exit.\n");

        ObjectMapper mapper = new ObjectMapper();

        DeliverCallback deliverCallback = (consumerTag, delivery) -> {
            String jsonMessage = new String(delivery.getBody(), "UTF-8");
            System.out.println("[x] Received JSON: " + jsonMessage);

            try {
                Pizza pizza = mapper.readValue(jsonMessage, Pizza.class);
                System.out.println("\nDeserialized Pizza Object:");
                System.out.println(pizza);
            } catch (Exception e) {
                System.err.println("Error deserializing Pizza: " + e.getMessage());
            }
        };
        channel.basicConsume(QUEUE_NAME, true, deliverCallback, consumerTag -> {});
    }
}