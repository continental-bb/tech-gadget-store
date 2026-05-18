package com.techstore.order.domain;

public record OrderCreatedEvent(String orderId, String userId, String product, int quantity, double price) {}