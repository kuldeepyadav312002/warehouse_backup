package com.warehouse.controllers;


import java.io.IOException;
import java.io.InputStream;
import java.util.List;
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

import com.warehouse.config.JwtUtil;
import com.warehouse.models.User;
import com.warehouse.payload.LoginRequestDTO;
import com.warehouse.payload.LoginResponseDTO;
import com.warehouse.service.FileService;
import com.warehouse.service.UserService;

import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/api/users")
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
    public ResponseEntity<User> uploadUserImage(@RequestParam("image") MultipartFile image,@PathVariable Long userID) throws IOException, java.io.IOException{

    	User userDto=this.userService.getUsersById(userID);


		String FileName;

			 FileName = this.fileService.uploadImage(path, image);



    	userDto.setPhoto(FileName);
    	User updateUser = this.userService.editUser(userID,userDto);

    	return new ResponseEntity<User>(updateUser,HttpStatus.OK);
    }


    // serve the image
    @GetMapping(value="/user/image/{imageName}",produces=MediaType.IMAGE_JPEG_VALUE)
    public void downloadImage(@PathVariable("imageName") String imageName,HttpServletResponse response) throws java.io.IOException{
    	InputStream resource= this.fileService.getresource(path, imageName);
    	response.setContentType(MediaType.IMAGE_JPEG_VALUE);
    	StreamUtils.copy(resource, response.getOutputStream());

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


