package com.dhanush.quizapp.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dhanush.quizapp.models.Product;
import com.dhanush.quizapp.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<Product> getAllProductDetails() {
        return productRepository.findAll();
    }

    public Product addProductDetails(Product product) {
        return productRepository.save(product);
    }

    public Product updateProductName(int product_id, String productName) {
        Product product = productRepository.findById(product_id)
                .orElseThrow(() -> new RuntimeException("Product not found for product id " + product_id));
        product.setProductname(productName);
        return productRepository.save(product);
    }

    public List<Product> findByProductName(String name) {
        return productRepository.findByProductname(name);
    }

}
