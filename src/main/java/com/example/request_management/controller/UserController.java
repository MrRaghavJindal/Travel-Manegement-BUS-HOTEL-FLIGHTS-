package com.example.request_management.controller;

import com.example.request_management.dto.CreateUserRequest;
import com.example.request_management.model.User;
import com.example.request_management.service.UserService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

   @PostMapping
public User createUser(@RequestBody CreateUserRequest request) {
    return userService.createUser(request);
}

@GetMapping()
public List<User> getAllUsers() {
    return userService.getAllUsers();
}
}