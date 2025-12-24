package com.abdulla.usermanagementsystem.service;

import com.abdulla.usermanagementsystem.model.User;
import com.abdulla.usermanagementsystem.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public User register(User user) {
        return repo.save(user);
    }

    public String login(String email, String password) {
        User user = repo.findByEmail(email);

        if (user != null && user.getPassword().equals(password)) {
            return email; // token will be generated from email
        }
        return null;
    }


    public List<User> getAllUsers() {
        return repo.findAll();
    }
}

