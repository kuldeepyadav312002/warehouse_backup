package com.warehouse.serviceImpl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.warehouse.DTOs.UserLocationDto;
import com.warehouse.models.User;
import com.warehouse.models.UserLocation;
import com.warehouse.repositories.UserLocationRepository;
import com.warehouse.repositories.UserRepository;
import com.warehouse.service.UserLocationService;

@Service
public class UserLocationServiceImpl implements UserLocationService{

	
	@Autowired
	private UserLocationRepository userlocrep;
	
	@Autowired
	private UserRepository userrepo;
	
	
	@Override
	public void updateUserLocation(Long userId, UserLocationDto locationDTO) {
	    Optional<User> userOpt = userrepo.findById(userId);

	    if (userOpt.isEmpty()) {
	        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found with ID: " + userId);
	    }

	    User user = userOpt.get();

	    UserLocation location = user.getLocation();
	    if (location == null) {
	        location = new UserLocation();
	        location.setUser(user);
	    }

	    location.setLattitude(locationDTO.getLattitude());
	    location.setLongitude(locationDTO.getLongitude());

	    userlocrep.save(location);
	}
	
	@Override
	public UserLocationDto getUserLocation(Long userId) {
	    return userlocrep.findById(userId)
	        .map(location -> {
	            UserLocationDto dto = new UserLocationDto();
	            dto.setLattitude(location.getLattitude());
	            dto.setLongitude(location.getLongitude());
	            return dto;
	        })
	        .orElseThrow(() -> new RuntimeException("Location not found for user ID: " + userId));
	}


}
