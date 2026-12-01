package com.warehouse.serviceImpl;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.warehouse.models.Datawarehouse;
import com.warehouse.models.ExpressInterest;
import com.warehouse.repositories.ExpressInterestRepository;
import com.warehouse.repositories.WarehouseRepository;
import com.warehouse.service.ExpressInterestService;

@Service
public class ExpressInterestServiceImpl implements ExpressInterestService{

	@Autowired
    private ExpressInterestRepository repository;
	@Autowired
	private  WarehouseRepository warehouserepo;

	@Override
	public ExpressInterest createInterest(Long warehouseID,ExpressInterest interest) {
		Optional<Datawarehouse> warehouseoptional= warehouserepo.findById(warehouseID);
		if(warehouseoptional.isPresent()) {
			Datawarehouse warehouse=warehouseoptional.get();
			interest.setWarehouse(warehouse);
		}
		return repository.save(interest);
	}

	@Override
	public List<ExpressInterest> getAllInterests() {
		// TODO Auto-generated method stub
		return repository.findAll();
	}

	@Override
	public ExpressInterest getInterestById(Long id) {
		// TODO Auto-generated method stub
		return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Interest not found with id: " + id));
	}

	@Override
	public ExpressInterest updateInterest(Long id, ExpressInterest interest) {
		 ExpressInterest existing = repository.findById(id)
	                .orElseThrow(() -> new NoSuchElementException("Interest not found with id: " + id));

	        existing.setName(interest.getName());
	        existing.setEmail(interest.getEmail());
	        existing.setPhone(interest.getPhone());
	        existing.setCompanyName(interest.getCompanyName());
	        existing.setDesignation(interest.getDesignation());
	        existing.setDateOfPossession(interest.getDateOfPossession());
	        existing.setDate(interest.getDate());
	        existing.setTime(interest.getTime());
	        existing.setMessage(interest.getMessage());

	        return repository.save(existing);
	}

}
