package com.techstore.auth.application;

public interface EventPublisher {
    void publish(String routingKey, Object event);
}