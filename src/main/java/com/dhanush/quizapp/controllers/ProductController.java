package com.dhanush.quizapp.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.dhanush.quizapp.models.Product;
import com.dhanush.quizapp.services.ProductService;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/Products")
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping("")
    public List<Product> getAllProductDetails() {
        return productService.getAllProductDetails();
    }

    @PostMapping("")
    public Product addProductDetails(@RequestBody Product product) {
        return productService.addProductDetails(product);
    }

    @PatchMapping("/{product_id}")
    public Product updateProductName(@PathVariable int product_id, @RequestBody Map<String, String> body) {
        return productService.updateProductName(product_id, body.get("productName"));
    }

    @GetMapping("Search")
    public List<Product> findByProductName(@RequestParam String name) {
        return productService.findByProductName(name);
    }

}
