package com.foodordering.dto;

import com.foodordering.entity.UserRole;

public class RegisterRequest {
    private String email;
    private String password;
    private String fullName;
    private UserRole role;

    public RegisterRequest() {}
    public RegisterRequest(String email, String password, String fullName, UserRole role) {
        this.email = email;
        this.password = password;
        this.fullName = fullName;
        this.role = role;
    }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public UserRole getRole() { return role; }
    public void setRole(UserRole role) { this.role = role; }
}
