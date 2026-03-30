package com.example.hoaxinh.hoaxinh.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "invoice")
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "order_id", nullable = false)
    private Orders orders_id;

    private String vatCompanyName;
    private String vatCompanyAddress;
    private String vatTaxCode;
    private String vatEmail;
}
