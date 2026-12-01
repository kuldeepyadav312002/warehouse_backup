package com.warehouse.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.warehouse.models.Datawarehouse;

public interface WarehouseRepository extends JpaRepository<Datawarehouse,Long> {

	List<Datawarehouse> findByUserId(Long userId);
	
	@Query("SELECT d FROM Datawarehouse d " +
	           "WHERE (:consType IS NULL OR d.consType = :consType) " +
	           "AND (:whouseType IS NULL OR d.whouseType = :whouseType) " +
	           "AND (:minRent IS NULL OR CAST(d.whouseRent AS double) >= :minRent) " +
	           "AND (:maxRent IS NULL OR CAST(d.whouseRent AS double) <= :maxRent)")
	    List<Datawarehouse> filterWarehouses(
	            @Param("consType") String consType,
	            @Param("whouseType") String whouseType,
	            @Param("minRent") Double minRent,
	            @Param("maxRent") Double maxRent,
	            @Param("sortBy") String sortBy
	    );

	

}
