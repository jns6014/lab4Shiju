/** Project: Lab 4 - Systems Integration Pizza Shop
 * Purpose Details: Pizza model class representing a pizza object with all fields,
 *                  constructor, getters, setters, and JSON serialization support.
 * Course: IST 242
 * Author: Joseph Shiju
 * Date Developed: 2026-03-27
 * Last Date Changed: 2026-03-31
 * Rev: 1.0
 */

package com.lab4;
import com.fasterxml.jackson.annotation.JsonProperty;
/**
 * Represents a Pizza object with all relevant fields for ordering.
 */
public class Pizza {

    /** The unique order ID for this pizza. */
    @JsonProperty("orderId")
    private int orderId;

    /** The size of the pizza (e.g., Small, Medium, Large). */
    @JsonProperty("size")
    private String size;

    /** The crust type of the pizza (e.g., Thin, Thick, Stuffed). */
    @JsonProperty("crust")
    private String crust;

    /** The sauce used on the pizza (e.g., Tomato, Alfredo, BBQ). */
    @JsonProperty("sauce")
    private String sauce;

    /** The toppings on the pizza as a comma-separated string. */
    @JsonProperty("toppings")
    private String toppings;

    /** The price of the pizza. */
    @JsonProperty("price")
    private double price;

    /** Default no-arg constructor required for JSON deserialization. */
    public Pizza() {}
    /**
     * Constructs a Pizza with all fields specified.
     *
     * @param orderId  The unique order ID.
     * @param size     The size of the pizza.
     * @param crust    The crust type.
     * @param sauce    The sauce type.
     * @param toppings The toppings as a comma-separated string.
     * @param price    The price of the pizza.
     */
    public Pizza(int orderId, String size, String crust, String sauce, String toppings, double price) {
        this.orderId  = orderId;
        this.size     = size;
        this.crust    = crust;
        this.sauce    = sauce;
        this.toppings = toppings;
        this.price    = price;
    }
    /**
     * Returns the order ID.
     * @return orderId
     */
    public int getOrderId() { return orderId; }

    /**
     * Returns the pizza size.
     * @return size
     */
    public String getSize() { return size; }

    /**
     * Returns the crust type.
     * @return crust
     */
    public String getCrust() { return crust; }

    /**
     * Returns the sauce type.
     * @return sauce
     */
    public String getSauce() { return sauce; }

    /**
     * Returns the toppings string.
     * @return toppings
     */
    public String getToppings() { return toppings; }

    /**
     * Returns the price of the pizza.
     * @return price
     */
    public double getPrice() { return price; }

    /**
     * Sets the order ID.
     * @param orderId The order ID to set.
     */
    public void setOrderId(int orderId) { this.orderId = orderId; }

    /**
     * Sets the pizza size.
     * @param size The size to set.
     */
    public void setSize(String size) { this.size = size; }

    /**
     * Sets the crust type.
     * @param crust The crust to set.
     */
    public void setCrust(String crust) { this.crust = crust; }

    /**
     * Sets the sauce type.
     * @param sauce The sauce to set.
     */
    public void setSauce(String sauce) { this.sauce = sauce; }

    /**
     * Sets the toppings.
     * @param toppings The toppings to set.
     */
    public void setToppings(String toppings) { this.toppings = toppings; }

    /**
     * Sets the price.
     * @param price The price to set.
     */
    public void setPrice(double price) { this.price = price; }

    /**
     * Converts the pizza to a pipe-delimited flat file string.
     * @return Flat file formatted string.
     */
    public String toFlatFile() {
        return orderId + "|" + size + "|" + crust + "|" + sauce + "|" + toppings + "|" + price;
    }
    /**
     * Parses a pipe-delimited flat file string and returns a Pizza object.
     * @param flatFile The flat file string to parse.
     * @return A Pizza object.
     */
    public static Pizza fromFlatFile(String flatFile) {
        String[] parts = flatFile.split("\\|");
        return new Pizza(
                Integer.parseInt(parts[0]),
                parts[1], parts[2], parts[3], parts[4],
                Double.parseDouble(parts[5])
        );
    }
    /**
     * Returns a human-readable string of the Pizza.
     * @return Formatted string of all pizza fields.
     */
    @Override
    public String toString() {
        return "Pizza {" +
                "\n  Order ID : " + orderId +
                "\n  Size     : " + size +
                "\n  Crust    : " + crust +
                "\n  Sauce    : " + sauce +
                "\n  Toppings : " + toppings +
                "\n  Price    : $" + String.format("%.2f", price) +
                "\n}";
    }
}