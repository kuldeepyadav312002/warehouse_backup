package com.warehouse.controllers;

import com.warehouse.config.JwtUtil;
import com.warehouse.models.User;
import com.warehouse.payload.LoginRequestDTO;
import com.warehouse.payload.LoginResponseDTO;
import com.warehouse.service.UserService;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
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
        Optional<User> userOpt = Optional.of(userService.loginOrRegister(loginRequest.getPhone()));

        if (userOpt.isPresent()) {
            User user = userOpt.get();
            String token = jwtUtil.generateToken(user.getPhone());

            //  Return user data along with token
            LoginResponseDTO response = new LoginResponseDTO(token, user);
            return ResponseEntity.ok(response);
        } else {
        	User user = userService.loginOrRegister(loginRequest.getPhone());

            String token = jwtUtil.generateToken(user.getPhone());
            LoginResponseDTO response = new LoginResponseDTO(token, user);

            return ResponseEntity.ok(response);
        }
    }
}
