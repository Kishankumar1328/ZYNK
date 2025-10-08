package com.example.Zynk.Controller;

import com.example.Zynk.DAO.UserDAO;
import com.example.Zynk.Entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserDAO userDAO;

    // Create User
    @PostMapping("/create")
    public User createUser(@RequestBody User user) {
        return userDAO.save(user);
    }

    // Get all Users
    @GetMapping
    public List<User> getAllUsers() {
        return userDAO.findAll();
    }

    // Get user by ID
    @GetMapping("/{id}")
    public User getUser(@PathVariable Long id) {
        return userDAO.findById(id).orElseThrow();
    }
}
