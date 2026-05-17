package com.jpa.h2.project.controller;

import com.jpa.h2.project.entity.User;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @PostMapping
    public User createUser(@RequestBody User user) {

    }

    @GetMapping
    public List<User> getAllUsers() {

    }


}
