package com.example.demo.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductsController {

    @GetMapping
    public ResponseEntity<List<HashMap<String, String>>> productList() {
        List<HashMap<String, String>> productList = new ArrayList<>();
        String[] products = {"iPhone 17 Air", "Samsung Galaxy Z", "Google Pixel 12"};

        for (String name : products) {
            HashMap<String, String> map = new HashMap<>();
            map.put("name", name);
            productList.add(map);
        }

        return new ResponseEntity<>(productList, HttpStatus.OK);
    }
}
