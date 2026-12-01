package com.warehouse.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.warehouse.models.Category;

public interface CategoryRepository extends JpaRepository<Category,Integer> {

}
