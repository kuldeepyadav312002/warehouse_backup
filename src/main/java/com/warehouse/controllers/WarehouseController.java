package com.warehouse.controllers;



import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.warehouse.models.Datawarehouse;
import com.warehouse.service.FileService;
import com.warehouse.service.WarehouseService;

import jakarta.servlet.http.HttpServletResponse;



@CrossOrigin("*")
@RestController
@RequestMapping("/api/v2/datawarehouses")
public class WarehouseController {

	@Value("${project.image}")
	 private String path;

	@Autowired
	private WarehouseService warehouseservice;

	@Autowired
	private FileService fileService;

	@PostMapping("/user/{userID}")
	public ResponseEntity<?> saveDatawarehouse(@PathVariable Long userID, @RequestBody Datawarehouse datawarehouse) {
	    try {
	        Datawarehouse saved = warehouseservice.saveDatawarehouse(userID, datawarehouse);
	        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	    } catch (RuntimeException e) {
	        Map<String, String> errorResponse = new HashMap<>();
	        errorResponse.put("error", e.getMessage());
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
	    } catch (Exception e) {
	        Map<String, String> errorResponse = new HashMap<>();
	        errorResponse.put("error", "Internal server error: " + e.getMessage());
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
	    }
	}



	@GetMapping("")
	public ResponseEntity<?> getAllDatawarehouse() {
	    try {
	        List<Datawarehouse> allData = warehouseservice.getAllDatawarehouse();

	        if (allData.isEmpty()) {
	            Map<String, String> response = new HashMap<>();
	            response.put("message", "No data found in warehouse");
	            return ResponseEntity.status(HttpStatus.NO_CONTENT).body(response); // or OK with message
	        }

	        return ResponseEntity.ok(allData);

	    } catch (RuntimeException e) {
	        Map<String, String> error = new HashMap<>();
	        error.put("error", e.getMessage());
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
	    }
	}


	@GetMapping("/{id}")
	public ResponseEntity<?> getwarehouseById(@PathVariable Long id) {
	    try {
	        Datawarehouse warehouse = warehouseservice.getDatawarehouseById(id);
	        return ResponseEntity.ok(warehouse);
	    } catch (RuntimeException e) {
	        Map<String, String> error = new HashMap<>();
	        error.put("error", "Datawarehouse entry with ID " + id + " not found");
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	    }
	}
	
	@GetMapping("/bypartner/{userId}")
	public ResponseEntity<?> getWarehousesByUser(@PathVariable Long userId) {
	    try {
	        List<Datawarehouse> warehouses = warehouseservice.getDatawarehouseByUserId(userId);

	        if (warehouses.isEmpty()) {
	            Map<String, String> error = new HashMap<>();
	            error.put("error", "No warehouses found for userId " + userId);
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	        }

	        return ResponseEntity.ok(warehouses);

	    } catch (RuntimeException e) {
	        Map<String, String> error = new HashMap<>();
	        error.put("error", "Something went wrong: " + e.getMessage());
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
	    }
	}
                                    
	 

	@PostMapping("/{warehouseID}/upload")
	public ResponseEntity<?> uploadWarehouseMedia(
	        @RequestParam("images") List<MultipartFile> images,
	        @RequestParam(value = "video", required = false) MultipartFile video,
	        @PathVariable Long warehouseID) {

	    try {
	        // Fetch warehouse
	        Datawarehouse warehouse = this.warehouseservice.getDatawarehouseById(warehouseID);
	        if (warehouse == null) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                    .body(Map.of("error", "Warehouse not found with ID: " + warehouseID));
	        }

	        // Existing images
	        List<String> existingImages = warehouse.getWhouseFilepath();
	        if (existingImages == null) {
	            existingImages = new ArrayList<>();
	        }

	        // Upload new images
	        List<String> imageFileNames = new ArrayList<>();
	        for (MultipartFile img : images) {
	            if (!img.isEmpty()) {
	                String fileName = this.fileService.uploadImage(path, img);

	                // Duplicate check
	                if (!existingImages.contains(fileName) && !imageFileNames.contains(fileName)) {
	                    imageFileNames.add(fileName);
	                }
	            }
	        }

	        // Check max 5 images after adding new ones
	        if (existingImages.size() + imageFileNames.size() > 5) {
	            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	                    .body(Map.of("error", "Cannot upload more than 5 images per warehouse. Already uploaded: "
	                            + existingImages.size()));
	        }

	        // Append new images
	        existingImages.addAll(imageFileNames);
	        warehouse.setWhouseFilepath(existingImages);

	        // Upload video if provided
	        if (video != null && !video.isEmpty()) {
	            String videoFileName = this.fileService.uploadImage(path, video);
	            warehouse.setVideoFilepath(videoFileName);
	        }

	        // Save updates
	        Datawarehouse updated = this.warehouseservice.editDatawarehouse(warehouse, warehouseID);

	        return ResponseEntity.ok().body(Map.of(
	                "message", "Files uploaded successfully",
	                "data", updated
	        ));

	    } catch (IOException e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body(Map.of("error", "Failed to upload file(s): " + e.getMessage()));
	    }
	}
	@GetMapping("/{warehouseID}/files")
	public ResponseEntity<?> getWarehouseFiles(@PathVariable Long warehouseID) {
	    Datawarehouse warehouse = this.warehouseservice.getDatawarehouseById(warehouseID);
	    if (warehouse == null) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND)
	                .body(Map.of("error", "Warehouse not found with ID: " + warehouseID));
	    }

	    return ResponseEntity.ok(Map.of(
	            "warehouseId", warehouseID,
	            "images", warehouse.getWhouseFilepath(),
	            "video", warehouse.getVideoFilepath()
	    ));
	}
      
	
	@GetMapping("/file/{fileName}")
	public void downloadFile(@PathVariable String fileName, HttpServletResponse response) {
	    try {
	        // Load file as stream
	        InputStream resource = this.fileService.getresource(path, fileName);

	        // Detect MIME type
	        String contentType = URLConnection.guessContentTypeFromName(fileName);
	        if (contentType == null) {
	            contentType = MediaType.APPLICATION_OCTET_STREAM_VALUE;
	        }

	        response.setContentType(contentType);

	        // If video, set additional headers 
	        if (contentType.startsWith("video/")) {
	            response.setHeader("Accept-Ranges", "bytes");
	        }

	        // Copy stream to response
	        StreamUtils.copy(resource, response.getOutputStream());

	    } catch (FileNotFoundException e) {
	        response.setStatus(HttpStatus.NOT_FOUND.value());
	        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
	        try {
	            response.getWriter().write("{\"error\": \"File not found: " + fileName + "\"}");
	        } catch (IOException ioException) {
	            ioException.printStackTrace();
	        }

	    } catch (IOException e) {
	        response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
	        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
	        try {
	            response.getWriter().write("{\"error\": \"Failed to serve file: " + e.getMessage() + "\"}");
	        } catch (IOException ioException) {
	            ioException.printStackTrace();
	        }
	    }
	}

	
	@GetMapping("/filter")
    public List<Datawarehouse> filterWarehouses(
            @RequestParam(required = false) String consType,
            @RequestParam(required = false) String whouseType,
            @RequestParam(required = false) Double minRent,
            @RequestParam(required = false) Double maxRent,
            @RequestParam(required = false) String sortBy
    ) {
        return warehouseservice.filterWarehouses(consType, whouseType, minRent, maxRent,sortBy);
    }

	@PutMapping("/{id}")
	public ResponseEntity<?> editProduct(@RequestBody Datawarehouse warehouse, @PathVariable Long id) {
	    try {
	        Datawarehouse updated = warehouseservice.editDatawarehouse(warehouse, id);
	        return ResponseEntity.ok(updated);
	    } catch (RuntimeException e) {
	        Map<String, String> error = new HashMap<>();
	        error.put("error", e.getMessage());
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
	    } catch (Exception e) {
	        Map<String, String> error = new HashMap<>();
	        error.put("error", "Failed to update product: " + e.getMessage());
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
	    }
	}
	
	@GetMapping("/byradius")
    public List<Datawarehouse> getNearbyWarehouses(
            @RequestParam double userLat,
            @RequestParam double userLng,
            @RequestParam double radiusKm
    ) {
        return warehouseservice.findNearby(userLat, userLng, radiusKm);
    }

}
