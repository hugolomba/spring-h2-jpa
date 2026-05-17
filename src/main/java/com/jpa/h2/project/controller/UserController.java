package com.jpa.h2.project.controller;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

    @PostMapping
    public User createUser(@RequestBody User user) {

    }

    @GetMapping
    public List<Users> getAllUsers() {

    }


}
