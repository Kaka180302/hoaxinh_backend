package com.example.hoaxinh.hoaxinh.repository;

import com.example.hoaxinh.hoaxinh.entity.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
}
