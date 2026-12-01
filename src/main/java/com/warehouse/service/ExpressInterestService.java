package com.warehouse.service;

import java.util.List;

import com.warehouse.models.ExpressInterest;

public interface ExpressInterestService {
	ExpressInterest createInterest(Long warehouseID,ExpressInterest interest);

    List<ExpressInterest> getAllInterests();

    ExpressInterest getInterestById(Long id);

    ExpressInterest updateInterest(Long id, ExpressInterest interest);
}
