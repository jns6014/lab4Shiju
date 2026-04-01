/** Project: Lab 4 - Systems Integration Pizza Shop
 * Purpose Details: Flat File Sender - converts a Pizza object to a pipe-delimited
 *                  flat file string and sends it over RabbitMQ.
 * Course: IST 242
 * Author: Joseph Shiju
 * Date Developed: 2026-03-27
 * Last Date Changed: 2026-03-31
 * Rev: 1.0
 */

package com.lab4;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.ConnectionFactory;
/**
 * FlatFileSender creates a Pizza object, converts it to a pipe-delimited
 * flat file string, and sends it over a RabbitMQ queue.
 */
public class FlatFileSender {

    /** The name of the RabbitMQ queue used for flat file pizza messages. */
    private static final String QUEUE_NAME = "pizza_flatfile_queue";
    /**
     * Main method - creates a Pizza, formats it as a flat file string, and sends it via RabbitMQ.
     *
     * @param args Command-line arguments (not used).
     * @throws Exception If the RabbitMQ connection or publishing fails.
     */
    public static void main(String[] args) throws Exception {

        Pizza pizza = new Pizza(303, "Small", "Thick", "BBQ", "Bacon, Onions", 10.99);
        System.out.println("Sending Pizza via Flat File:");
        System.out.println(pizza);

        String flatFile = pizza.toFlatFile();
        System.out.println("\nFlat File String: " + flatFile);

        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");

        try (Connection connection = factory.newConnection();
             Channel channel = connection.createChannel()) {

            channel.queueDeclare(QUEUE_NAME, false, false, false, null);
            channel.basicPublish("", QUEUE_NAME, null, flatFile.getBytes("UTF-8"));
            System.out.println("\n[x] Pizza flat file sent to queue: " + QUEUE_NAME);
        }
    }
}