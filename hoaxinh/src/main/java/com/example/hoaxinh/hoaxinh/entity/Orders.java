package com.example.hoaxinh.hoaxinh.entity;

import com.example.hoaxinh.hoaxinh.constant.OrdersStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@Table(name = "orders")
public class Orders {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    private BigDecimal totalPrice;

    @Enumerated(EnumType.STRING)
    private OrdersStatus status;

    private LocalDateTime createdAt;

    @JsonIgnore
    @OneToMany(mappedBy = "order")
    private List<OrderItems> orderItems;
}
