package com.warehouse.service;

import java.util.List;

import com.warehouse.models.Datawarehouse;

public interface WarehouseService {


		public List<Datawarehouse> getAllDatawarehouse();
		public Datawarehouse getDatawarehouseById(Long warehouseId);
		public Datawarehouse editDatawarehouse(Datawarehouse datawarehouse,Long warehouseId);
		public Datawarehouse saveDatawarehouse(Long userID, Datawarehouse datawarehouse);



}
