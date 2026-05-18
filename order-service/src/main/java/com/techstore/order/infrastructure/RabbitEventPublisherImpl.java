package com.techstore.order.infrastructure;

import com.techstore.order.application.EventPublisher;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component @RequiredArgsConstructor
public class RabbitEventPublisherImpl implements EventPublisher {
    private final RabbitTemplate rabbitTemplate;
    @Override public void publish(String routingKey, Object event) {
        rabbitTemplate.convertAndSend("app.exchange", routingKey, event);
    }
}