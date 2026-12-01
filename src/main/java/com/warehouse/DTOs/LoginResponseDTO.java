package com.warehouse.DTOs;

import com.warehouse.models.User;

public class LoginResponseDTO {
    private String token;   // ✅ Your backend JWT token
    private User user;      // ✅ User info to show in app

    public LoginResponseDTO(String token, User user) {
        this.token = token;
        this.user = user;
    }

    // Getters and Setters
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
