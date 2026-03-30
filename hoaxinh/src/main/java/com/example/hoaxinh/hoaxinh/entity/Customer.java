package com.example.hoaxinh.hoaxinh.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table(name = "customer")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String phoneNumber;
    private String Address;
    private String email;

    @JsonIgnore
    @OneToMany(mappedBy = "customer")
    private List<Orders> orders;
}
