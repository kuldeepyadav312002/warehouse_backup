package com.warehouse.DTOs;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor

public class AdminLoginResponse {
    private String message;
    private String username;
    private Long adminId;

    public AdminLoginResponse(String message, String username, Long adminId) {
        this.message = message;
        this.username = username;
        this.adminId = adminId;
    }
    // getters
}