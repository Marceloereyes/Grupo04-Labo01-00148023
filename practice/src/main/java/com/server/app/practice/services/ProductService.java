package com.server.app.practice.services;

import com.server.app.practice.model.Producto;
import com.server.app.practice.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;

    public List<Producto> getAllProducts() {
        return productRepository.findAll();
    }
}