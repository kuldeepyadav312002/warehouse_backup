package com.warehouse.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.warehouse.models.ExpressInterest;

public interface ExpressInterestRepository extends JpaRepository<ExpressInterest, Long> {
}
