package com.warehouse.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.warehouse.models.Amenities;
import com.warehouse.models.Datawarehouse;
import com.warehouse.repositories.AmenitiesRepository;
import com.warehouse.repositories.WarehouseRepository;
import com.warehouse.service.AmenitiesService;

import lombok.RequiredArgsConstructor;


@RequiredArgsConstructor
@Service
public class AmenitiesServiceImpl implements AmenitiesService {

	private final AmenitiesRepository amenitiesrepo;
    private final WarehouseRepository warehouserepo;

	

	

	

	@Override
	public Amenities createAmenities(Long warehouseID,Amenities amenities) {
Optional<Datawarehouse> warehouseoptional= warehouserepo.findById(warehouseID);
		if(warehouseoptional.isPresent()) {
			Datawarehouse warehouse=warehouseoptional.get();
			amenities.setWarehouse(warehouse);
		}
		return this.amenitiesrepo.save(amenities);
	}

	@Override
	public Amenities getById(Long amenityId) {
		
		return this.amenitiesrepo.findById(amenityId).get();
	}

	@Override
	public List<Amenities> getAllAmenities() {
	
		return this.amenitiesrepo.findAll();
	}

	@Override
	public void deleteAmenity(Long amenityId) {
	
		 this.amenitiesrepo.deleteById(amenityId);
	}

	


@Override
public Amenities updateAmenities(Long id, Amenities amenities) {
Amenities amenity=amenitiesrepo.findById(id).orElseThrow(()-> new RuntimeException("User is not found"));
amenity.setFire_noc(amenities.isFire_noc());
amenity.setElectricity(amenities.getElectricity());
amenity.setNo_of_fan(amenities.getNo_of_fan());
amenity.setNo_of_light(amenities.getNo_of_light());
amenity.setP_backup(amenities.isP_backup());
amenity.setOffice_space(amenities.isOffice_space());
amenity.setDock_levelers(amenities.isDock_levelers());
amenity.setNo_of_toilets(amenities.getNo_of_toilets());
amenity.setTruck_parking_slots(amenities.getTruck_parking_slots());
amenity.setBike_parking_slots(amenities.getBike_parking_slots());
amenity.setLength(amenities.getLength());
amenity.setWidth(amenities.getWidth());
amenity.setSide_height(amenities.getSide_height());
amenity.setCenter_height(amenities.getCenter_height());
amenity.setNo_of_docks(amenities.getNo_of_docks());
amenity.setHeight_of_dock(amenities.getHeight_of_dock());
amenity.setFlooring_type(amenities.getFlooring_type());
amenity.setFurnicing_type(amenities.getFurnicing_type());
amenity.setFlexi_model(amenities.isFlexi_model());
		return amenitiesrepo.save(amenity);
	}



}
