package com.warehouse.controllers;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.warehouse.models.Datawarehouse;
import com.warehouse.service.WarehouseService;


@RestController
public class WarehouseController {
	
	@Autowired
	private WarehouseService warehouseservice;

	@PostMapping("/saveDatawarehouse")
	public ResponseEntity<?>saveDatawarehouse(@RequestBody Datawarehouse datawarehouse){
		return new ResponseEntity<>(warehouseservice.saveDatawarehouse(datawarehouse),HttpStatus.CREATED);
	}
		
		
	@GetMapping("/")
	public ResponseEntity<?> getAllDatawarehouse(){
			return new ResponseEntity<>(warehouseservice.getAllDatawarehouse(),HttpStatus.OK);
	}
	
	@PostMapping("/editDatawarehouse/{id}")
	public ResponseEntity<?> editProduct(@RequestBody Datawarehouse warehouse,@PathVariable Long id){
		return new ResponseEntity<>(warehouseservice.editDatawarehouse(warehouse,id),HttpStatus.OK);
		
	}
}
