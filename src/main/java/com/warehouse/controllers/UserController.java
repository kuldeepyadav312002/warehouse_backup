package com.warehouse.controllers;


import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.warehouse.DTOs.LoginRequestDTO;
import com.warehouse.DTOs.LoginResponseDTO;
import com.warehouse.config.JwtUtil;
import com.warehouse.models.User;
import com.warehouse.service.FileService;
import com.warehouse.service.UserService;

import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/api/v1/users")
public class UserController {

	@Value("${project.image}")
	 private String path;
    private UserService userService;
	private FileService fileService;


	  private final JwtUtil jwtUtil;

	  @Autowired
	    public UserController(UserService userService, JwtUtil jwtUtil, FileService fileService ) {
	        this.userService = userService;
	        this.jwtUtil = jwtUtil;
	        this.fileService=fileService;
	    }


	  @PostMapping("")
	  public ResponseEntity<?> registerUser(@RequestBody User user) {
	      try {
	          User created = userService.registerUser(user);
	          return ResponseEntity.ok(created);
	      } catch (RuntimeException e) {
	          // Wrap message into a JSON-like structure
	          Map<String, String> errorResponse = new HashMap<>();
	          errorResponse.put("error", e.getMessage());

	          return ResponseEntity
	                  .status(HttpStatus.CONFLICT)
	                  .body(errorResponse);
	      }
	  }


	  @PutMapping("/{id}")
	  public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody User user) {
	      try {
	          User updatedUser = userService.editUser(id, user);
	          return ResponseEntity.ok(updatedUser);
	      } catch (RuntimeException e) {
	          Map<String, String> errorResponse = new HashMap<>();
	          errorResponse.put("error", e.getMessage());
	          return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
	      }
	  }


	  @DeleteMapping("/{id}")
	  public ResponseEntity<?> deleteUser(@PathVariable Long id) {
	      try {
	          userService.deleteUser(id);
	          Map<String, String> successResponse = new HashMap<>();
	          successResponse.put("message", "Successfully deleted user with ID: " + id);
	          return ResponseEntity.ok(successResponse);
	      } catch (RuntimeException e) {
	          Map<String, String> errorResponse = new HashMap<>();
	          errorResponse.put("error", e.getMessage());
	          return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
	      }
	  }


	  @GetMapping("")
	  public ResponseEntity<?> getAllUsers() {
	      try {
	          List<User> users = userService.getAllUser();
	          if (users.isEmpty()) {
	              Map<String, String> response = new HashMap<>();
	              response.put("message", "No users found");
	              return ResponseEntity.status(HttpStatus.NO_CONTENT).body(response); // or OK with message
	          }
	          return ResponseEntity.ok(users);
	      } catch (RuntimeException e) {
	          Map<String, String> errorResponse = new HashMap<>();
	          errorResponse.put("error", e.getMessage());
	          return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
	      }
	  }


	  @GetMapping("/{id}")
	  public ResponseEntity<?> getUserById(@PathVariable Long id) {
	      try {
	          User user = userService.getUsersById(id);
	          return ResponseEntity.ok(user);
	      } catch (RuntimeException e) {
	          Map<String, String> errorResponse = new HashMap<>();
	          errorResponse.put("error", e.getMessage());
	          return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
	      }
	  }







	  @PostMapping("/{userID}/image")
	  public ResponseEntity<?> uploadUserImage(@RequestParam("image") MultipartFile image, @PathVariable Long userID) {
	      try {
	          // Check if image is empty
	          if (image.isEmpty()) {
	              Map<String, String> errorResponse = new HashMap<>();
	              errorResponse.put("error", "Uploaded image file is empty");
	              return ResponseEntity.badRequest().body(errorResponse);
	          }

	          // Check if user exists
	          User user = this.userService.getUsersById(userID); // can throw exception

	          // Upload the image
	          String fileName = this.fileService.uploadImage(path, image);

	          // Set image filename in user
	          user.setPhoto(fileName);
	          User updatedUser = this.userService.editUser(userID, user);

	          return ResponseEntity.ok(updatedUser);

	      } catch (RuntimeException e) {
	          Map<String, String> errorResponse = new HashMap<>();
	          errorResponse.put("error", e.getMessage());
	          return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
	      } catch (IOException e) {
	          Map<String, String> errorResponse = new HashMap<>();
	          errorResponse.put("error", "Failed to upload image: " + e.getMessage());
	          return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
	      }
	  }



	  @GetMapping("/image/{imageName}")
	  public void downloadImage(@PathVariable("imageName") String imageName, HttpServletResponse response) {
	      try {
	          // Get image stream from service
	          InputStream resource = this.fileService.getresource(path, imageName);

	          // Infer content type (optional fallback)
	          String contentType = URLConnection.guessContentTypeFromName(imageName);
	          if (contentType == null) {
	              contentType = MediaType.APPLICATION_OCTET_STREAM_VALUE;
	          }

	          response.setContentType(contentType);
	          StreamUtils.copy(resource, response.getOutputStream());

	      } catch (FileNotFoundException e) {
	          // File not found - return JSON error
	          response.setStatus(HttpStatus.NOT_FOUND.value());
	          response.setContentType(MediaType.APPLICATION_JSON_VALUE);
	          try {
	              response.getWriter().write("{\"error\": \"Image not found: " + imageName + "\"}");
	          } catch (IOException ioException) {
	              ioException.printStackTrace();
	          }

	      } catch (IOException e) {
	          // General IO error
	          response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
	          response.setContentType(MediaType.APPLICATION_JSON_VALUE);
	          try {
	              response.getWriter().write("{\"error\": \"Failed to serve image: " + e.getMessage() + "\"}");
	          } catch (IOException ioException) {
	              ioException.printStackTrace();
	          }
	      }
	  }


    
    

}


