package com.jpa.h2.project.controller;

import com.jpa.h2.project.entity.User;
import com.jpa.h2.project.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


// The controller is who is dealing with the http requests.
// It receives the request and call the methods in SERVICE who is the one dealing ith the business logic.

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.createUser(user);

    }

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }


}
