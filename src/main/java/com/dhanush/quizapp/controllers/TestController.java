package com.dhanush.quizapp.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.dhanush.quizapp.models.User;
import com.dhanush.quizapp.repository.UserRepository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class TestController {
    @Autowired
    private UserRepository userRepository;

    @GetMapping("/")
    public String requestMethodName() {
        List<User> t1 = userRepository.findAll();
        System.out.println(t1);
        return t1.toString();
    }

}
