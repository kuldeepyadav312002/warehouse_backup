package com.warehouse.controllers;


import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.warehouse.DTOs.UserLocationDto;
import com.warehouse.service.UserLocationService;

@RestController
@RequestMapping("/api/v1/users")
@CrossOrigin(origins = "*")
public class UserLocationController {

    @Autowired
    private UserLocationService userLocationService;

    @PostMapping("/{userId}/location")
    public ResponseEntity<?> updateUserLocation(@PathVariable Long userId, @RequestBody UserLocationDto locationDTO) {
        try {
            userLocationService.updateUserLocation(userId, locationDTO);

            Map<String, String> success = new HashMap<>();
            success.put("message", "User location updated successfully.");
            return ResponseEntity.ok(success);

        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);

        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Failed to update user location: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    
    @GetMapping("/{userId}/location")
    public ResponseEntity<?> getUserLocation(@PathVariable Long userId) {
        try {
            UserLocationDto location = userLocationService.getUserLocation(userId);
            return ResponseEntity.ok(location);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        } catch (Exception e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Failed to retrieve user location: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

}
