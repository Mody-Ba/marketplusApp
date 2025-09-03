package com.tradepro.marketplus.entity;

import com.tradepro.marketplus.enums.OrderStatus;
import com.tradepro.marketplus.enums.PayementMethode;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@Entity(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User buyer;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItem> items;

    private BigDecimal totalAmount;

    @Enumerated(EnumType.STRING)
    private PayementMethode paymentMethod; // CASH, MOBILE_MONEY

    @Enumerated(EnumType.STRING)
    private OrderStatus status; // PENDING, PREPARING, OUT_FOR_DELIVERY, DELIVERED, CANCELLED

    private String deliveryZone;
    private String deliveryAddress;
    private String deliveryNotes;

    private Instant createdAt = Instant.now();

    // getters / setters...
}
