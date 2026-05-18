package com.techstore.order.application;
import com.techstore.order.domain.Order;
import java.util.Optional;

public interface OrderRepository {
    Order save(Order order);
    Optional<Order> findByOrderId(String orderId);
}