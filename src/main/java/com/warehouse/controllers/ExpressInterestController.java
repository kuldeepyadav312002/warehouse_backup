package com.warehouse.controllers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.warehouse.models.Amenities;
import com.warehouse.models.ExpressInterest;
import com.warehouse.service.ExpressInterestService;
@RestController
@RequestMapping("/api/v4/interests")
@CrossOrigin(origins = "*")
public class ExpressInterestController {

	@Autowired
    private ExpressInterestService service;

    // Create
    @PostMapping("/warehouse/{warehouseID}")
    public ResponseEntity<?> createInterest(@PathVariable Long warehouseID,@RequestBody ExpressInterest interest) {
    	try {
	        ExpressInterest savedInterest = service.createInterest( warehouseID, interest);
	        return ResponseEntity.status(HttpStatus.CREATED).body(savedInterest);
	    } catch (RuntimeException ex) {
	        Map<String, String> error = new HashMap<>();
	        error.put("error", "Error occurred when creating interest: " + ex.getMessage());
	        return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
	    }
        
    }

    // Get all
    @GetMapping
    public List<ExpressInterest> getAllInterests() {
        return service.getAllInterests();
    }

    // Get by ID
    @GetMapping("/{id}")
    public ExpressInterest getInterestById(@PathVariable Long id) {
        return service.getInterestById(id);
    }

    // Update
    @PutMapping("/{id}")
    public ExpressInterest updateInterest(@PathVariable Long id, @RequestBody ExpressInterest interest) {
        return service.updateInterest(id, interest);
    }
}
