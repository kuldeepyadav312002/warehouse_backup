package com.warehouse.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.warehouse.models.Datawarehouse;

public interface WarehouseRepository extends JpaRepository<Datawarehouse,Long> {

	Datawarehouse getByuserId(Long id);


}
