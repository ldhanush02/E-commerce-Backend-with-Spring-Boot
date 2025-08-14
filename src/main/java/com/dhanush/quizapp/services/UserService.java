package com.dhanush.quizapp.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dhanush.quizapp.models.User;
import com.dhanush.quizapp.repository.UserRepository;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public List<User> getAllUserDetails() {
        return userRepository.findAll();
    }

    public Optional<User> getUserDetailsById(int id) {
        return userRepository.findById(id);
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public User updateNameOfSpecificId(int userId, String name) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found for userId" + userId));
        user.setName(name);
        return userRepository.save(user);
    }

    public User UpdateEntityofSpecificId(int userId, User user) {
        user.setId(userId);
        return userRepository.save(user);
    }

    public String deleteUserById(int userId) {
        if (userRepository.existsById(userId)) {
            userRepository.deleteById(userId);
            return "User Deleted SucessFully";
        } else {
            return "User not found";
        }
    }

    public List<String> findByName(String name) {
        return userRepository.findByNameAndSorted(name);
    }
}
