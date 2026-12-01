package com.warehouse.service;

import java.util.List;

import com.warehouse.models.Datawarehouse;

public interface WarehouseService {


		public List<Datawarehouse> getAllDatawarehouse();
		public Datawarehouse getDatawarehouseById(Long warehouseId);
		public List<Datawarehouse> getDatawarehouseByUserId(Long userId);
		public Datawarehouse editDatawarehouse(Datawarehouse datawarehouse,Long warehouseId);
		public Datawarehouse saveDatawarehouse(Long userID, Datawarehouse datawarehouse);
		List<Datawarehouse> filterWarehouses(String consType, String whouseType, Double minRent, Double maxRent, String sortBy);
		//public Datawarehouse saveWarehouselatlong(Datawarehouse warehouse);
		public List<Datawarehouse> findNearby(double userLat, double userLng, double radiusKm);
		



}
