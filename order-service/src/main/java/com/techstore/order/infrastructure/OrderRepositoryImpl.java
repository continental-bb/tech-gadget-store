package com.techstore.order.infrastructure;

import com.techstore.order.application.OrderRepository;
import com.techstore.order.domain.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository @RequiredArgsConstructor
public class OrderRepositoryImpl implements OrderRepository {
    private final OrderJpaRepository jpaRepo;

    @Override public Order save(Order order) {
        OrderJpaEntity e = new OrderJpaEntity();
        e.setId(order.getId()); e.setUserId(order.getUserId());
        e.setProduct(order.getProduct()); e.setQuantity(order.getQuantity());
        e.setStatus(order.getStatus()); e.setPrice(order.getPrice());
        return mapToDomain(jpaRepo.save(e));
    }

    @Override public Optional<Order> findByOrderId(String id) {
        return jpaRepo.findById(id).map(this::mapToDomain);
    }

    private Order mapToDomain(OrderJpaEntity e) {
        return new Order(e.getUserId(), e.getProduct(), e.getQuantity());
    }
}