package com.warehouse.service;

import com.warehouse.models.Datawarehouse;
import java.util.List;

public interface WarehouseService {
	
	public  Datawarehouse saveDatawarehouse(Datawarehouse datawarehouse);
		public List<Datawarehouse> getAllDatawarehouse();
		public Datawarehouse getDatawarehouseById(Long userId);
		public Datawarehouse editDatawarehouse(Datawarehouse datawarehouse,Long userId);
	

}
