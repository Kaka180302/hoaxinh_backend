package com.example.hoaxinh.hoaxinh.repository;

import com.example.hoaxinh.hoaxinh.entity.OrderItems;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderItemsRepository extends JpaRepository<OrderItems, Long> {
}
