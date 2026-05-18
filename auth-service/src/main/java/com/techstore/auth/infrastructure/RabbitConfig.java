package com.techstore.auth.infrastructure;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
    public static final String EXCHANGE = "app.exchange";

    @Bean TopicExchange appExchange() { return new TopicExchange(EXCHANGE); }

    // DLX for failed messages
    @Bean DirectExchange dlxExchange() { return new DirectExchange("dlx.exchange", true, false); }
    @Bean Queue dlqQueue() { return QueueBuilder.durable("dlq.q").build(); }
    @Bean Binding dlqBinding(DirectExchange dlx, Queue dlq) {
        return BindingBuilder.bind(dlq).to(dlx).with("*.dlq");
    }

    // Example: Order Service (Publisher only, no queue needed)
    // Other services will add queues + bindings here
}