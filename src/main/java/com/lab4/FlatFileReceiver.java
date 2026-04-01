/** Project: Lab 4 - Systems Integration Pizza Shop
 * Purpose Details: Flat File Receiver - listens on a RabbitMQ queue, receives a
 *                  pipe-delimited flat file string, reconstructs the Pizza object,
 *                  and prints its fields to the console.
 * Course: IST 242
 * Author: Joseph Shiju
 * Date Developed: 2026-03-27
 * Last Date Changed: 2026-03-31
 * Rev: 1.0
 */
package com.lab4;

import com.rabbitmq.client.*;
/**
 * FlatFileReceiver listens on the pizza flat file RabbitMQ queue,
 * receives pipe-delimited flat file strings, parses them back
 * into Pizza objects, and prints the results to the console.
 */
public class FlatFileReceiver {

    /** The name of the RabbitMQ queue to listen on for flat file messages. */
    private static final String QUEUE_NAME = "pizza_flatfile_queue";
    /**
     * Main method - connects to RabbitMQ and listens for incoming flat file Pizza messages.
     *
     * @param args Command-line arguments (not used).
     * @throws Exception If the RabbitMQ connection or channel setup fails.
     */
    public static void main(String[] args) throws Exception {

        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");

        Connection connection = factory.newConnection();
        Channel channel = connection.createChannel();

        channel.queueDeclare(QUEUE_NAME, false, false, false, null);
        System.out.println("[*] Waiting for Pizza flat file messages on queue: " + QUEUE_NAME);
        System.out.println("[*] Press CTRL+C to exit.\n");

        DeliverCallback deliverCallback = (consumerTag, delivery) -> {
            String flatFile = new String(delivery.getBody(), "UTF-8");
            System.out.println("[x] Received Flat File: " + flatFile);

            Pizza pizza = Pizza.fromFlatFile(flatFile);
            System.out.println("\nReconstructed Pizza Object:");
            System.out.println(pizza);
        };
        channel.basicConsume(QUEUE_NAME, true, deliverCallback, consumerTag -> {});
    }
}