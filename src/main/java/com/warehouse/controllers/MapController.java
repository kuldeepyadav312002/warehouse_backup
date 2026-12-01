package com.warehouse.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.warehouse.models.Map;
import com.warehouse.service.MapService;

@RestController
public class MapController {

    @Autowired
    private MapService mapservice;

    // POST request to create a new map
    @PostMapping("/CreateMap")
    public ResponseEntity<?> createMap(@RequestBody Map map) {
        try {
            // Ensure that incoming request body has valid data
            if (map.getPickupLat() == null || map.getPickupLng() == null || 
                map.getDropLat() == null || map.getDropLng() == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Latitude and Longitude values cannot be null");
            }

            Map created = mapservice.createMap(map);
            return ResponseEntity.ok(created);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Error creating map: " + e.getMessage());
        }
    }

    // GET request to fetch all maps
    @GetMapping("/getAllMaps")
    public ResponseEntity<List<Map>> getAll() {
        List<Map> maps = mapservice.getAllMap();
        return ResponseEntity.ok(maps);
    }
}
