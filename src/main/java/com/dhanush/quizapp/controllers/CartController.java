package com.dhanush.quizapp.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.dhanush.quizapp.models.Cart;
import com.dhanush.quizapp.models.Product;
import com.dhanush.quizapp.models.User;
import com.dhanush.quizapp.services.CartService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/Cart")
public class CartController {

    @Autowired
    private CartService cartService;

    @PostMapping("/addToCart")
    public User addToCart(@RequestBody Cart cart) {
        return cartService.addToCart(cart);
    }

    @GetMapping("/getProducts")
    public List<Product> getUserCartProductDetails(@RequestParam("user_id") int user_id) {
        return cartService.getUserCartProductDetails(user_id);
    }

    @GetMapping("/getUsers")
    public List<User> getPoductCartUserDetails(@RequestParam("product_id") int product_id) {
        return cartService.getPoductCartUserDetails(product_id);
    }

}
