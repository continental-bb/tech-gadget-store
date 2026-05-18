package com.techstore.order.presentation;

import com.techstore.order.application.CreateOrderRequest;
import com.techstore.order.application.CreateOrderUseCase;
import com.techstore.order.domain.Order;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/orders") @RequiredArgsConstructor
public class OrderController {
    private final CreateOrderUseCase useCase;
    @PostMapping public ResponseEntity<Order> create(@RequestBody CreateOrderRequest req) {
        return ResponseEntity.ok(useCase.createOrder(req));
    }
}