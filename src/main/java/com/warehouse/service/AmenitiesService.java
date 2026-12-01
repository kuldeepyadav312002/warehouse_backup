package com.warehouse.service;

import java.util.List;
import java.util.Optional;

import com.warehouse.models.Amenities;

public interface AmenitiesService {
public Amenities createAmenities(Long warehouseID,Amenities amenities);
public Amenities getById(Long amenityId);
public List<Amenities> getAllAmenities();
public Amenities updateAmenities(Long id,Amenities amenities);
public void deleteAmenity(Long amenityId);
}
