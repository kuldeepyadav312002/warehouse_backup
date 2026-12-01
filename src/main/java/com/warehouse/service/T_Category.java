package com.warehouse.service;

import java.util.*;

import org.springframework.http.ResponseEntity;

import com.warehouse.models.Category;
import com.warehouse.models.Datawarehouse;

public interface T_Category {

 public Category CreateCategoty(Category category);
 public List<Category> GetAllCategory();
 public Category getCategoryById(Integer categoryId);
 void deleteCategory(Integer id);
}
