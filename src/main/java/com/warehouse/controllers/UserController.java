package com.warehouse.controllers;

import java.util.List;
import java.util.Optional;

import org.hibernate.usertype.UserType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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

import com.warehouse.config.JwtUtil;
import com.warehouse.models.User;
import com.warehouse.payload.LoginRequestDTO;
import com.warehouse.payload.LoginResponseDTO;
import com.warehouse.service.FileService;
import com.warehouse.service.UserService;

import io.jsonwebtoken.io.IOException;

@RestController
@RequestMapping("/api/users")
public class UserController {


    private UserService userService;
	private FileService fileService;
	
	  private final JwtUtil jwtUtil;

	  @Autowired
	    public UserController(UserService userService, JwtUtil jwtUtil) {
	        this.userService = userService;
	        this.jwtUtil = jwtUtil;
	        this.fileService=fileService;
	    }
    

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody User user) {
        try {
            User created = userService.registerUser(user);
            return ResponseEntity.ok(created);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user) {
        return ResponseEntity.ok(userService.editUser(id, user));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUser());
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        try {
            User user = userService.getUsersById(id);  // This will directly return a User or throw an exception
            return ResponseEntity.ok(user);            // Return the user if found
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();  // Return 404 if user not found
        }
    }

    
    //user image upload
    @PostMapping("/user/image/upload/{userID}")
    public ResponseEntity<User> uploadUserImage(@RequestParam("image") MultipartFile image,@PathVariable Long userID){
    	
    	User userDto=this.userService.getUsersById(userID);
    	String path = null;
		String FileName = null;
		try {
			FileName = this.fileService.uploadImage(path, image);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (java.io.IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	
    	userDto.setPhoto(FileName);
    	User updateUser = this.userService.editUser(userID,userDto);
    	
    	return new ResponseEntity<User>(updateUser,HttpStatus.OK);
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


