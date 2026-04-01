/** Project: Lab 4 - Systems Integration Pizza Shop
 * Purpose Details: RabbitMQ Sender - serializes a Pizza object to JSON
 *                  and publishes it to a RabbitMQ queue.
 * Course: IST 242
 * Author: Joseph Shiju
 * Date Developed: 2026-03-27
 * Last Date Changed: 2026-03-31
 * Rev: 1.0
 */

package com.lab4;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;

/**
 * RabbitMQSender connects to a local RabbitMQ broker and sends
 * a serialized Pizza JSON message to a named queue.
 */
public class RabbitMQSender {
    /** The name of the RabbitMQ queue used for pizza messages. */
    private static final String QUEUE_NAME = "pizza_queue";

    /**
     * Main method - creates a Pizza, serializes it to JSON, and sends it via RabbitMQ.
     *
     * @param args Command-line arguments (not used).
     * @throws Exception If connection or publishing fails.
     */
    public static void main(String[] args) throws Exception {

        Pizza pizza = new Pizza(101, "Large", "Thin", "Tomato", "Pepperoni, Mushrooms", 14.99);
        System.out.println("Sending Pizza via RabbitMQ:");
        System.out.println(pizza);

        ObjectMapper mapper = new ObjectMapper();
        String jsonMessage = mapper.writeValueAsString(pizza);
        System.out.println("\nJSON Payload: " + jsonMessage);

        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");

        try (Connection connection = factory.newConnection();
             Channel channel = connection.createChannel()) {

            channel.queueDeclare(QUEUE_NAME, false, false, false, null);
            channel.basicPublish("", QUEUE_NAME, null, jsonMessage.getBytes("UTF-8"));
            System.out.println("\n[x] Pizza JSON sent to queue: " + QUEUE_NAME);
        }
    }
}