package com.techstore.order.application;

import com.techstore.order.domain.Order;
import com.techstore.order.domain.OrderCreatedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateOrderUseCase {
    private final OrderRepository orderRepository;
    private final EventPublisher eventPublisher;

    public Order createOrder(CreateOrderRequest request) {
        Order order = new Order(request.userId(), request.product(), request.quantity());
        orderRepository.save(order);
        eventPublisher.publish("order.created", new OrderCreatedEvent(
            order.getId(), order.getUserId(), order.getProduct(), 
            order.getQuantity(), order.getPrice()));
        return order;
    }
}