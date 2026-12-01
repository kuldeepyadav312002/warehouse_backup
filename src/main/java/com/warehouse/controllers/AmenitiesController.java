package com.warehouse.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.warehouse.models.Amenities;
import com.warehouse.service.AmenitiesService;

@RestController
@RequestMapping("api/v3/amenities")
public class AmenitiesController {
	private AmenitiesService amenitiesservice;

	public AmenitiesController(AmenitiesService amenitiesservice) {
		super();
		this.amenitiesservice = amenitiesservice;
	}



	@PostMapping("/warehouse/{warehouseID}")
	public ResponseEntity<?> createAmenity(@PathVariable Long warehouseID, @RequestBody Amenities amenities) {
	    try {
	        Amenities savedAmenity = amenitiesservice.createAmenities(warehouseID, amenities);
	        return ResponseEntity.status(HttpStatus.CREATED).body(savedAmenity);
	    } catch (RuntimeException ex) {
	        Map<String, String> error = new HashMap<>();
	        error.put("error", "Error occurred when creating amenity: " + ex.getMessage());
	        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
	    }
	}



	@GetMapping("")
	public ResponseEntity<?> getAllAmenities() {
	    try {
	        List<Amenities> amenitiesList = amenitiesservice.getAllAmenities();

	        if (amenitiesList.isEmpty()) {
	            Map<String, String> response = new HashMap<>();
	            response.put("message", "No amenities found");
	            return ResponseEntity.status(HttpStatus.NO_CONTENT).body(response);  // or 200 OK with message
	        }

	        return ResponseEntity.ok(amenitiesList);

	    } catch (RuntimeException e) {
	        Map<String, String> error = new HashMap<>();
	        error.put("error", "Failed to fetch amenities: " + e.getMessage());
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
	    }
	}

	
	@GetMapping("/{id}")
	public ResponseEntity<?> getByAmenityId(@PathVariable Long id) {
	    try {
	        Amenities amenity = amenitiesservice.getById(id);
	        return ResponseEntity.ok(amenity);
	    } catch (RuntimeException e) {
	        Map<String, String> error = new HashMap<>();
	        error.put("error", "Amenity with ID " + id + " not found");
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	    }
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> updateAmenity(@PathVariable Long id, @RequestBody Amenities amenities) {
	    try {
	        Amenities updatedAmenity = amenitiesservice.updateAmenities(id, amenities);
	        return ResponseEntity.ok(updatedAmenity);
	    } catch (RuntimeException e) {
	        Map<String, String> error = new HashMap<>();
	        error.put("error", "Amenity update failed: " + e.getMessage());
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	    } catch (Exception e) {
	        Map<String, String> error = new HashMap<>();
	        error.put("error", "Internal error: " + e.getMessage());
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
	    }
	}

	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteAmenity(@PathVariable Long id) {
	    try {
	        amenitiesservice.deleteAmenity(id);

	        Map<String, String> response = new HashMap<>();
	        response.put("message", "Amenity with ID " + id + " deleted successfully");
	        return ResponseEntity.ok(response);

	    } catch (RuntimeException e) {
	        Map<String, String> error = new HashMap<>();
	        error.put("error", "Failed to delete amenity: " + e.getMessage());
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	    }
	}

}
