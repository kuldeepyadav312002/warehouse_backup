package com.warehouse.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.warehouse.models.Amenities;

public interface AmenitiesRepository extends JpaRepository<Amenities,Long> {

}
