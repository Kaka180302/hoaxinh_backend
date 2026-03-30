package com.example.hoaxinh.hoaxinh.repository;

import com.example.hoaxinh.hoaxinh.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}
