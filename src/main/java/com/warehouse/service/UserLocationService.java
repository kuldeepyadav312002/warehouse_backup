package com.warehouse.service;

import com.warehouse.DTOs.UserLocationDto;

public interface UserLocationService {

	
public void updateUserLocation(Long userId,UserLocationDto locationdto);
UserLocationDto getUserLocation(Long userId);

}
