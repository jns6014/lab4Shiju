/** Project: Lab 4 - Systems Integration Pizza Shop
 * Purpose Details: Web Service Receiver - starts a simple HTTP server on port 8080,
 *                  receives an incoming Pizza JSON payload, deserializes it,
 *                  and prints the Pizza object fields to the console.
 * Course: IST 242
 * Author: Joseph Shiju
 * Date Developed: 2026-03-27
 * Last Date Changed: 2026-03-31
 * Rev: 1.0
 */
package com.lab4;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
/**
 * WebServiceReceiver starts a lightweight HTTP server that listens on port 8080
 * at the /pizza endpoint. When a POST request is received, it reads the JSON body,
 * deserializes it into a Pizza object, and prints it to the console.
 */
public class WebServiceReceiver {
    /** The port number the HTTP server listens on. */
    private static final int PORT = 8080;
    /**
     * Main method - starts the HTTP server and registers the pizza handler.
     *
     * @param args Command-line arguments (not used).
     * @throws Exception If the server fails to start.
     */
    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(PORT), 0);
        server.createContext("/pizza", new PizzaHandler());
        server.setExecutor(null);
        server.start();
        System.out.println("[*] Web Service Receiver started on port " + PORT);
        System.out.println("[*] Waiting for Pizza JSON at http://localhost:" + PORT + "/pizza");
        System.out.println("[*] Press CTRL+C to stop.\n");
    }
    /**
     * PizzaHandler handles incoming HTTP POST requests containing Pizza JSON payloads.
     */
    static class PizzaHandler implements HttpHandler {

        /**
         * Handles an incoming HTTP exchange, reads the JSON body,
         * deserializes it into a Pizza, and prints it to the console.
         *
         * @param exchange The HTTP exchange object.
         * @throws IOException If reading or writing fails.
         */
        @Override
        public void handle(HttpExchange exchange) throws IOException {

            if ("POST".equalsIgnoreCase(exchange.getRequestMethod())) {

                InputStream is = exchange.getRequestBody();
                String jsonBody = new String(is.readAllBytes(), "UTF-8");
                System.out.println("[x] Received JSON from Web Service:");
                System.out.println(jsonBody);

                try {
                    ObjectMapper mapper = new ObjectMapper();
                    Pizza pizza = mapper.readValue(jsonBody, Pizza.class);
                    System.out.println("\nDeserialized Pizza Object:");
                    System.out.println(pizza);
                } catch (Exception e) {
                    System.err.println("Error deserializing Pizza: " + e.getMessage());
                }

                String response = "Pizza received successfully!";
                exchange.sendResponseHeaders(200, response.length());
                OutputStream os = exchange.getResponseBody();
                os.write(response.getBytes());
                os.close();

            } else {
                exchange.sendResponseHeaders(405, -1);
            }
        }
    }
}