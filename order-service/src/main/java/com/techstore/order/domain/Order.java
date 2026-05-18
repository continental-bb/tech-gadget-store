package com.techstore.order.domain;

public class Order {
    private final String id;
    private final String userId;
    private final String product;
    private final int quantity;
    private final String status;
    private final double price;

    public Order(String userId, String product, int quantity) {
        this.id = java.util.UUID.randomUUID().toString();
        this.userId = userId;
        this.product = product;
        this.quantity = quantity;
        this.status = "CREATED";
        this.price = 99.99;
    }

    public String getId() { return id; }
    public String getUserId() { return userId; }
    public String getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public String getStatus() { return status; }
    public double getPrice() { return price; }
}