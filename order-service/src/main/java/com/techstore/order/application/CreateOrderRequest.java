package com.techstore.order.application;
public record CreateOrderRequest(String userId, String product, int quantity) {}