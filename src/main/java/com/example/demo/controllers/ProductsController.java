package com.example.demo.controllers;

import com.example.demo.entity.Products;
import com.example.demo.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/products")
public class ProductsController {

    private final ProductService service;

    public ProductsController(ProductService service) {
        this.service = service;
    }

    // Create/Update
    @PostMapping
    public ResponseEntity<Products> save(@RequestBody Products product) {
        return new ResponseEntity<>(service.save(product), HttpStatus.OK);
    }

    // Delete by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        return service.delete(id) ? ResponseEntity.ok("Deleted successfully") : ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product not found");
    }

    // Find by ID
    @GetMapping("/{id}")
    public ResponseEntity<Products> search(@PathVariable Long id) {
        return service.search(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    // Find all
    @GetMapping
    public ResponseEntity<List<Products>> searchAll() {
        return new ResponseEntity<>(service.searchAll(), HttpStatus.OK);
    }

}
