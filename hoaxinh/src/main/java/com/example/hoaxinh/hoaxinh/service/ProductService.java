package com.example.hoaxinh.hoaxinh.service;

import com.example.hoaxinh.hoaxinh.entity.Product;
import com.example.hoaxinh.hoaxinh.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Get Product by Id
    public Product getProductById(Long id){
        return productRepository.findById(id).orElse(null);
    }

    // Create Product

    public Product createProduct(Product product) {
        return productRepository.save(product);
    }
}
