package com.warehouse.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.warehouse.models.Datawarehouse;
import com.warehouse.models.User;
import com.warehouse.repositories.UserRepository;
import com.warehouse.repositories.WarehouseRepository;




@Service
public class WarehouseServiceImpl implements WarehouseService{

	@Autowired
	private WarehouseRepository warehouserepo;

	@Autowired
	private UserRepository userrepo;

	@Override
	public Datawarehouse saveDatawarehouse(Long userID,Datawarehouse datawarehouse) {

		Optional<User> useroptional= userrepo.findById(userID);
		if(useroptional.isPresent()) {
			User user=useroptional.get();
			datawarehouse.setUser(user);
		}
		return warehouserepo.save(datawarehouse);
	}

	@Override
	public List<Datawarehouse> getAllDatawarehouse() {
		// TODOware Auto-generated method stub
		return warehouserepo.findAll();
	}

	@Override
	public Datawarehouse getDatawarehouseById(Long userId) {
		// TODO Auto-generated method stub
		return warehouserepo.findById(userId).get();
	}

	@Override
	public Datawarehouse editDatawarehouse(Datawarehouse d, Long userId) {
		Datawarehouse oldwarehouse=warehouserepo.findById(userId).get();
		oldwarehouse.setWhouseAddress(d.getWhouseAddress());
		oldwarehouse.setWhouseType(d.getWhouseType());
		oldwarehouse.setConsType(d.getConsType());
		oldwarehouse.setWhouseFloor(d.getWhouseFloor());
		oldwarehouse.setWhouseCarpetAria(d.getWhouseCarpetAria());
		oldwarehouse.setIsAvaiable(d.getIsAvaiable());
		oldwarehouse.setWhouseRent(d.getWhouseRent());
		oldwarehouse.setWhouseMaintenance(d.getWhouseMaintenance());
		oldwarehouse.setWhouseExpected(d.getWhouseExpected());
		oldwarehouse.setWhouseToken(d.getWhouseToken());
		oldwarehouse.setWhouseLockin(d.getWhouseLockin());
		oldwarehouse.setWhouseName(d.getWhouseName());
		oldwarehouse.setWhouseFilepath(d.getWhouseFilepath());
		oldwarehouse.setMobile(d.getMobile());
		return warehouserepo.save(oldwarehouse);
	}




}
