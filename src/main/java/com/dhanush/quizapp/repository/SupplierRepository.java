package com.dhanush.quizapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dhanush.quizapp.models.Supplier;

public interface SupplierRepository extends JpaRepository<Supplier, Integer> {

}
