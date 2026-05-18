package com.techstore.order.application;

public interface EventPublisher {
    void publish(String routingKey, Object event);
}