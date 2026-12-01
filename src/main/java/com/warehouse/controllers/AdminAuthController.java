package com.warehouse.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.warehouse.DTOs.AdminLoginRequest;
import com.warehouse.DTOs.AdminLoginResponse;
import com.warehouse.models.Admin;
import com.warehouse.service.AdminAuthService;

@RestController
@RequestMapping("/admin/auth")
public class AdminAuthController {

    private final AdminAuthService adminAuthService;

    public AdminAuthController(AdminAuthService adminAuthService) {
        this.adminAuthService = adminAuthService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AdminLoginRequest request) {
        try {
            Admin admin = adminAuthService.login(request.getUsername(), request.getPassword());
            AdminLoginResponse response = new AdminLoginResponse(
                    "Login successful", admin.getUsername(), admin.getId());
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.status(401).body(
                    new AdminLoginResponse("Invalid credentials", null, null));
        }
    }
}
