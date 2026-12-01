package com.warehouse.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.warehouse.models.WarehouseDistanceRequest;
import com.warehouse.utils.DistanceUtil;
import com.warehouse.utils.GeocodingService;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v2/datawarehouses")
public class WarehouseDistanceController {

    @PostMapping("/distance")
    public ResponseEntity<?> calculateDistance(@RequestBody WarehouseDistanceRequest request) {
        
        // Step 1: Convert warehouse address to latitude and longitude using Geocoding service
        double warehouseLat = GeocodingService.getLatitudeFromAddress(request.getWhouseAddress());
        double warehouseLon = GeocodingService.getLongitudeFromAddress(request.getWhouseAddress());

        // Step 2: Calculate distance between user and warehouse using Haversine formula
        double distance = DistanceUtil.calculateDistance(request.getUserLatitude(), 
                                                         request.getUserLongitude(), 
                                                         warehouseLat, 
                                                         warehouseLon);

        // Step 3: Create the response JSON with distance and message
        Map<String, Object> response = new HashMap<>();
        response.put("distance in Km", distance);
        response.put("message", "Distance from user to warehouse successfully calculated.");

        // Return the response as JSON
        return ResponseEntity.ok(response);
    }
}
