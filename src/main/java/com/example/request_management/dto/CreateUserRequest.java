package com.example.request_management.dto;

import com.example.request_management.model.User;

public class CreateUserRequest {
    private String departmentId;
    private User.UserType userType;

    // getters and setters
    public String getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(String departmentId) {
        this.departmentId = departmentId;
    }

    public User.UserType getUserType() {
        return userType;
    }

    public void setUserType(User.UserType userType) {
        this.userType = userType;
    }
}
