package com.example.hoaxinh.hoaxinh.repository;

import com.example.hoaxinh.hoaxinh.entity.Orders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrdersRepository extends JpaRepository<Orders, Long> {
}
