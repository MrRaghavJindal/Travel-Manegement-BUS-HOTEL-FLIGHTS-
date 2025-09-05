package com.example.request_management.service;

import com.example.request_management.model.User;
import com.example.request_management.repository.UserRepository;
import org.springframework.stereotype.Service;
import com.example.request_management.dto.CreateUserRequest;
import java.util.List;
@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(CreateUserRequest request) {
        User user = User.builder()
                .departmentId(request.getDepartmentId())
                .userType(request.getUserType())
                .build();
        return userRepository.save(user);
    }

    public User getUser(Long userId) {
        return userRepository.findById(userId).orElse(null);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}
