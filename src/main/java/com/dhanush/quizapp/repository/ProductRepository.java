package com.dhanush.quizapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dhanush.quizapp.models.Product;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    List<Product> findByProductname(String productname);

}
