package com.tradepro.marketplus.entity;


import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
public class OrderItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Order order;
    @ManyToOne private Product product;
    private Integer quantity;
    private BigDecimal priceAtPurchase;
    // getters / setters...
}
