package com.techstore.order.infrastructure;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity @Table(name = "orders") @Getter @Setter @NoArgsConstructor
public class OrderJpaEntity {
    @Id private String id;
    private String userId, product, status;
    private int quantity;
    private double price;
}