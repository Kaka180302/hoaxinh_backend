package com.example.hoaxinh.hoaxinh.repository;

import com.example.hoaxinh.hoaxinh.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
}
