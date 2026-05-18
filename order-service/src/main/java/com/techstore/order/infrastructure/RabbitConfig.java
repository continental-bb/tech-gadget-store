package com.techstore.order.infrastructure;

import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
    public static final String EXCHANGE = "app.exchange";
    @Bean public TopicExchange appExchange() {
        return new TopicExchange(EXCHANGE);
    }
}