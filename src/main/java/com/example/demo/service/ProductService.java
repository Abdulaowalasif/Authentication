package com.example.demo.service;

import com.example.demo.entity.Products;
import com.example.demo.repositories.ProductRepo;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepo repo;

    public ProductService(ProductRepo repo) {
        this.repo = repo;
    }

    public Products save(Products product) {
        return repo.save(product);
    }

    public boolean delete(Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return true;
        }
        return false;
    }

    public Optional<Products> search(Long id) {
        return repo.findById(id);
    }

    public List<Products> searchAll() {
        return repo.findAll();
    }
}