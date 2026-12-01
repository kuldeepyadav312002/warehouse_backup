package com.warehouse.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.warehouse.models.UserLocation;

public interface UserLocationRepository extends JpaRepository<UserLocation,Long> {

}
