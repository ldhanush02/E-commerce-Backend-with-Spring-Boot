package com.dhanush.quizapp.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dhanush.quizapp.models.Supplier;
import com.dhanush.quizapp.services.SupplierService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/Suppliers")
public class SupplierController {

    @Autowired
    private SupplierService supplierService;

    @GetMapping("")
    public List<Supplier> getAllSuppliersDetails() {
        return supplierService.getAllSuppliersDetails();
    }

    @GetMapping("/{supplierId}")
    public Supplier getAllSuppliersDetailsById(@PathVariable("supplierId") int supplierId) {
        return supplierService.getAllSuppliersDetailsById(supplierId);
    }

    @PostMapping("")
    public Supplier addSupplier(@RequestBody Supplier supplier) {
        return supplierService.addSupplier(supplier);
    }

}
