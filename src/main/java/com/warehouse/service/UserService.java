package com.warehouse.service;

import java.util.List;
import java.util.Optional;

import com.warehouse.models.User;

public interface UserService {
	 User registerUser(User user);
	    List<User> getAllUser();
	    User getUsersById(Long id);
	    User editUser(Long id, User user);
	    void deleteUser(Long id);
//	    Optional<User> loginWithPhone(String phone);
	    User loginOrRegister(String phone);

	
	
	
}
