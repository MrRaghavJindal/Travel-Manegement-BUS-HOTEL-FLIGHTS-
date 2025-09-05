package com.example.request_management.repository;

import com.example.request_management.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findByDepartmentId(String departmentId);
}
