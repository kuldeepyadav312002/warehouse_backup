package com.warehouse.controllers;

import com.google.firebase.auth.FirebaseToken;
import com.warehouse.DTOs.LoginRequestDTO;
import com.warehouse.DTOs.LoginResponseDTO;
import com.warehouse.config.JwtUtil;
import com.warehouse.models.User;
import org.springframework.http.HttpStatus;
import com.warehouse.service.UserService;
import com.warehouse.utils.FirebaseTokenVerifier;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final UserService userService;
    private final JwtUtil jwtUtil;

    @Autowired
    public AuthController(UserService userService, JwtUtil jwtUtil) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody LoginRequestDTO loginRequest) {
        try {
            // Step 1: Verify Firebase Token
            FirebaseToken decodedToken = FirebaseTokenVerifier.verifyIdToken(loginRequest.getFirebaseToken());
            String firebaseUid = decodedToken.getUid();

            System.out.println("Firebase UID verified: " + firebaseUid);

            // Step 2: Login or Register
            User user = userService.loginOrRegister(loginRequest.getPhone());

            // Step 3: Generate JWT Token
            String jwtToken = jwtUtil.generateToken(user.getPhone());

            // Step 4: Prepare and Return Response
            LoginResponseDTO response = new LoginResponseDTO(jwtToken, user);
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            // Step 5: Return JSON-formatted error
            Map<String, String> errorResponse = new HashMap<>();
            errorResponse.put("error", "Firebase token invalid: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorResponse);
        }
    }

}
