package com.dhanush.quizapp.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dhanush.quizapp.models.User;
import com.dhanush.quizapp.repository.UserRepository;
import com.dhanush.quizapp.services.UserService;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("")
    public List<User> getAllUserDetails() {
        return userService.getAllUserDetails();
    }

    @GetMapping("/{userId}")
    public Optional<User> getUserDetailsById(@PathVariable("userId") int id) {
        return userService.getUserDetailsById(id);
    }

    @PostMapping("")
    public User createUser(@RequestBody User user) {
        return userService.createUser(user);
    }

    @PatchMapping("/{userId}")
    public User updateNameOfSpecificId(@PathVariable int userId, @RequestBody Map<String, String> body) {
        return userService.updateNameOfSpecificId(userId, body.get("name"));
    }

    @PutMapping("/{userId}")
    public User UpdateEntityofSpecificId(@PathVariable int userId, @RequestBody User user) {
        return userService.UpdateEntityofSpecificId(userId, user);
    }

    @DeleteMapping("/{userId}")
    public String deleteUserById(@PathVariable int userId) {
        return userService.deleteUserById(userId);
    }

    @GetMapping("/search")
    public List<String> findByName(@RequestParam String name) {
        return userService.findByName(name);
    }

}
