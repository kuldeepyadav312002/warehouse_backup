package com.warehouse.service;

import java.util.List;

import com.warehouse.models.Map;

public interface MapService {

	
	public List<Map>getAllMap();
	public Map createMap(Map map);
}
