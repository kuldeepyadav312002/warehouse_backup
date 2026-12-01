package com.warehouse.serviceImpl;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.warehouse.models.Amenities;
import com.warehouse.models.Datawarehouse;
import com.warehouse.models.User;
import com.warehouse.repositories.UserRepository;
import com.warehouse.repositories.WarehouseRepository;
import com.warehouse.service.WarehouseService;
import com.warehouse.utils.GeocodingService;
import java.math.BigDecimal;





@Service
public class WarehouseServiceImpl implements WarehouseService{

	@Autowired
	private WarehouseRepository warehouserepo;

	@Autowired
	private UserRepository userrepo;

	@Override
	public Datawarehouse saveDatawarehouse(Long userID, Datawarehouse datawarehouse) {

	    // 🔹 1. User set karo
	    Optional<User> useroptional = userrepo.findById(userID);
	    if (useroptional.isPresent()) {
	        User user = useroptional.get();
	        datawarehouse.setUser(user);
	    }

	    // 🔹 2. Address → Latitude/Longitude convert karo
	    if (datawarehouse.getWhouseAddress() != null && !datawarehouse.getWhouseAddress().isEmpty()) {
	        double lat = GeocodingService.getLatitudeFromAddress(datawarehouse.getWhouseAddress());
	        double lng = GeocodingService.getLongitudeFromAddress(datawarehouse.getWhouseAddress());

	        datawarehouse.setLatitude(lat);
	        datawarehouse.setLongitude(lng);
	    }

	    // 🔹 3. Amenities set karo (One-to-Many relation maintain karne ke liye)
	    List<Amenities> amenitieses = datawarehouse.getAmenities();
	    if (amenitieses != null) {
	        for (Amenities amenities1 : amenitieses) {
	            amenities1.setWarehouse(datawarehouse);
	        }
	    }

	    // 🔹 4. Total Amount calculate karo
	    try {
	        double rent = parseToDouble(datawarehouse.getWhouseRent());
	        double maintenance = parseToDouble(datawarehouse.getWhouseMaintenance());
	        double carpetArea = parseToDouble(datawarehouse.getWhouseCarpetAria());

	        double total = (rent + maintenance) * carpetArea;
	        datawarehouse.setTotalAmount(BigDecimal.valueOf(total).toPlainString());

	    } catch (Exception e) {
	        datawarehouse.setTotalAmount("0");
	    }

	    // 🔹 5. Save warehouse
	    return warehouserepo.save(datawarehouse);
	}

	/**
	 * Helper method: String ko double me safely convert karega
	 * e.g. "1500 sq ft" -> 1500
	 */
	private double parseToDouble(String value) {
	    if (value == null || value.isEmpty()) return 0.0;
	    String cleaned = value.replaceAll("[^0-9.]", ""); // sirf numbers & dot allow
	    if (cleaned.isEmpty()) return 0.0;
	    return Double.parseDouble(cleaned);
	}

	@Override
	public List<Datawarehouse> getAllDatawarehouse() {
		// TODOware Auto-generated method stub
		return warehouserepo.findAll();
	}

	@Override
	public Datawarehouse getDatawarehouseById(Long warehouseId) {
		// TODO Auto-generated method stub
		return warehouserepo.findById(warehouseId).get();
	}

	@Override
	public Datawarehouse editDatawarehouse(Datawarehouse d, Long warehouseId) {
	    Datawarehouse oldwarehouse = warehouserepo.findById(warehouseId).orElseThrow(
	            () -> new RuntimeException("Warehouse not found with id: " + warehouseId));

	    // 🔹 1. Address update + lat/long set
	    if (d.getWhouseAddress() != null && !d.getWhouseAddress().isEmpty()) {
	        oldwarehouse.setWhouseAddress(d.getWhouseAddress());

	        double lat = GeocodingService.getLatitudeFromAddress(d.getWhouseAddress());
	        double lng = GeocodingService.getLongitudeFromAddress(d.getWhouseAddress());

	        oldwarehouse.setLatitude(lat);
	        oldwarehouse.setLongitude(lng);
	    }

	    // 🔹 2. Other fields update
	    oldwarehouse.setWhouseType(d.getWhouseType());
	    oldwarehouse.setConsType(d.getConsType());
	    oldwarehouse.setWhouseFloor(d.getWhouseFloor());
	    oldwarehouse.setWhouseCarpetAria(d.getWhouseCarpetAria());
	    oldwarehouse.setAvaiable(d.isAvaiable());
	    oldwarehouse.setWhouseRent(d.getWhouseRent());
	    oldwarehouse.setWhouseMaintenance(d.getWhouseMaintenance());
	    oldwarehouse.setWhouseExpected(d.getWhouseExpected());
	    oldwarehouse.setNoOfFloor(d.getNoOfFloor());
	    oldwarehouse.setSecurityDep(d.getSecurityDep());
	    oldwarehouse.setWhouseLockin(d.getWhouseLockin());
	    oldwarehouse.setWhouseName(d.getWhouseName());
	    oldwarehouse.setMobile(d.getMobile());
	    
	    if (d.getWhouseFilepath() != null && !d.getWhouseFilepath().isEmpty()) {
	        List<String> existingFiles = oldwarehouse.getWhouseFilepath();
	        if (existingFiles == null) {
	            existingFiles = new ArrayList<>();
	        }

	        for (String newFile : d.getWhouseFilepath()) {
	            if (newFile != null && !newFile.trim().isEmpty() && !existingFiles.contains(newFile)) {
	                existingFiles.add(newFile);
	            }
	        }

	        oldwarehouse.setWhouseFilepath(existingFiles);
	    }
	    

	    // 🔹 3. Total Amount recalculate
	    try {
	        double rent = parseToDoubleto(oldwarehouse.getWhouseRent());
	        double maintenance = parseToDoubleto(oldwarehouse.getWhouseMaintenance());
	        double carpetArea = parseToDoubleto(oldwarehouse.getWhouseCarpetAria());

	        double total = (rent + maintenance) * carpetArea;
	        oldwarehouse.setTotalAmount(BigDecimal.valueOf(total).toPlainString());
	    } catch (Exception e) {
	        oldwarehouse.setTotalAmount("0");
	    }

	    // 🔹 4. Save updated warehouse
	    return warehouserepo.save(oldwarehouse);
	}

	/**
	 * Helper method: String ko double me safely convert karega
	 * e.g. "1500 sq ft" -> 1500
	 */
	private double parseToDoubleto(String value) {
	    if (value == null || value.isEmpty()) return 0.0;
	    String cleaned = value.replaceAll("[^0-9.]", ""); // sirf numbers & dot allow
	    if (cleaned.isEmpty()) return 0.0;
	    return Double.parseDouble(cleaned);
	}



	@Override
	public List<Datawarehouse> getDatawarehouseByUserId(Long userId) {
		// TODO Auto-generated method stub
		return warehouserepo.findByUserId(userId);
	}

	@Override
	public List<Datawarehouse> filterWarehouses(String consType, String whouseType, Double minRent, Double maxRent,
			String sortBy) {
		List<Datawarehouse> warehouses = warehouserepo.filterWarehouses(consType, whouseType, minRent, maxRent,sortBy);

	    if (sortBy == null || warehouses.isEmpty()) return warehouses;

	    switch (sortBy) {
	        case "priceAsc" -> warehouses.sort(Comparator.comparingDouble(w -> parseDouble(w.getWhouseRent())));
	        case "priceDesc" -> warehouses.sort(Comparator.comparingDouble((Datawarehouse w) -> parseDouble(w.getWhouseRent())).reversed());
	        case "areaAsc" -> warehouses.sort(Comparator.comparingDouble(w -> extractArea(w.getWhouseCarpetAria())));
	        case "areaDesc" -> warehouses.sort(Comparator.comparingDouble((Datawarehouse w) -> extractArea(w.getWhouseCarpetAria())).reversed());
	    }

	    return warehouses;
	}
	
	
	
	
	
	

	// Helper to parse rent
	private double parseDouble(String rentStr) {
	    try {
	        return Double.parseDouble(rentStr.replaceAll("[^0-9.]", ""));
	    } catch (Exception e) {
	        return 0.0;
	    }
	}

	// Helper to extract numeric area from "1500 sq ft"
	private double extractArea(String areaStr) {
	    try {
	        return Double.parseDouble(areaStr.replaceAll("[^0-9.]", ""));
	    } catch (Exception e) {
	        return 0.0;
	    }
	
	}

	@Override
	public List<Datawarehouse> findNearby(double userLat, double userLng, double radiusKm) {
        List<Datawarehouse> all = warehouserepo.findAll();

        return all.stream()
                .filter(wh -> wh.getLatitude() != null && wh.getLongitude() != null)
                .filter(wh -> distance(userLat, userLng, wh.getLatitude(), wh.getLongitude()) <= radiusKm)
                .toList();
    }

    // Haversine formula to calculate distance (in KM)
    private double distance(double lat1, double lon1, double lat2, double lon2) {
        final int R = 6371; // Radius of Earth in KM
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2)
                + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                * Math.sin(dLon / 2) * Math.sin(dLon / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return R * c;
    }

//	@Override
//	public Datawarehouse saveWarehouselatlong(Datawarehouse warehouse) {
//		
//	        // Convert address → lat/long
//		if (warehouse.getWhouseAddress() != null && !warehouse.getWhouseAddress().isEmpty()) {
//	        double lat = GeocodingService.getLatitudeFromAddress(warehouse.getWhouseAddress());
//	        double lng = GeocodingService.getLongitudeFromAddress(warehouse.getWhouseAddress());
//
//	        // latitude aur longitude fields apne Datawarehouse model me add kar lena
//	        warehouse.setLatitude(lat);
//	        warehouse.setLongitude(lng);
//	    }
//
//	        return warehouserepo.save(warehouse);
//	    
//
//	}
//	
	
	
	
}
