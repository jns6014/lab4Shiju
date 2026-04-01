/** Project: Lab 4 - Systems Integration Pizza Shop
 * Purpose Details: Web Service Sender - serializes a Pizza object to JSON
 *                  and sends it via HTTP POST to the local web service receiver.
 * Course: IST 242
 * Author: Joseph Shiju
 * Date Developed: 2026-03-27
 * Last Date Changed: 2026-03-31
 * Rev: 1.0
 */
package com.lab4;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
/**
 * WebServiceSender creates a Pizza object, serializes it to JSON,
 * and sends it via HTTP POST to the WebServiceReceiver running on localhost.
 */
public class WebServiceSender {
    /** The URL of the local web service receiver endpoint. */
    private static final String SERVICE_URL = "http://localhost:8080/pizza";
    /**
     * Main method - builds a Pizza, converts it to JSON, and POSTs it to the web service.
     *
     * @param args Command-line arguments (not used).
     * @throws Exception If the HTTP connection or request fails.
     */
    public static void main(String[] args) throws Exception {

        Pizza pizza = new Pizza(202, "Medium", "Stuffed", "Alfredo", "Chicken, Spinach", 16.49);
        System.out.println("Sending Pizza via Web Service:");
        System.out.println(pizza);

        ObjectMapper mapper = new ObjectMapper();
        String jsonPayload = mapper.writeValueAsString(pizza);
        System.out.println("\nJSON Payload: " + jsonPayload);

        URL url = new URL(SERVICE_URL);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json; utf-8");
        conn.setRequestProperty("Accept", "application/json");
        conn.setDoOutput(true);

        try (OutputStream os = conn.getOutputStream()) {
            byte[] input = jsonPayload.getBytes("utf-8");
            os.write(input, 0, input.length);
        }
        int responseCode = conn.getResponseCode();
        System.out.println("\n[x] HTTP Response Code: " + responseCode);

        if (responseCode == 200) {
            System.out.println("[x] Pizza successfully sent to Web Service.");
        } else {
            System.out.println("[!] Unexpected response code: " + responseCode);
        }
        conn.disconnect();
    }
}