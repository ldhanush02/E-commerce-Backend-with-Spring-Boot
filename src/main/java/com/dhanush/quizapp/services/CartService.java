package com.dhanush.quizapp.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dhanush.quizapp.models.Cart;
import com.dhanush.quizapp.models.Product;
import com.dhanush.quizapp.models.User;
import com.dhanush.quizapp.repository.ProductRepository;
import com.dhanush.quizapp.repository.UserRepository;

@Service
public class CartService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ProductRepository productRepository;

    public User addToCart(Cart cart) {
        User user = userRepository.findById(cart.getUser_id())
                .orElseThrow(() -> new RuntimeException("User Not found for id " + cart.getUser_id()));
        Product product = productRepository.findById(cart.getProduct_id())
                .orElseThrow(() -> new RuntimeException("Product not found for id " + cart.getProduct_id()));
        user.getProducts().add(product);
        return userRepository.save(user);
    }

    public List<Product> getUserCartProductDetails(int user_id) {
        User user = userRepository.findById(user_id)
                .orElseThrow(() -> new RuntimeException("User not found for id " + user_id));
        return user.getProducts();
    }

    public List<User> getPoductCartUserDetails(int product_id) {
        Product product = productRepository.findById(product_id)
                .orElseThrow(() -> new RuntimeException("Product not found for id " + product_id));
        return product.getUsers();
    }

}
