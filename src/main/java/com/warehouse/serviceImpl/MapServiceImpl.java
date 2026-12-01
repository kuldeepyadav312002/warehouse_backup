package com.warehouse.serviceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.warehouse.models.Map;
import com.warehouse.repositories.MapRepository;
import com.warehouse.service.MapService;

@Service
public class MapServiceImpl implements MapService {

	
	@Autowired
	private MapRepository maprepo;
	
	@Override
	public Map createMap(Map map) {
		
		return maprepo.save(map);
	}

	@Override
	public List<Map> getAllMap() {
		// TODO Auto-generated method stub
		return maprepo.findAll();
	}

}
