package com.warehouse.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.warehouse.models.Category;
import com.warehouse.service.T_Category;

import java.util.List;

@RestController

public class CategoryController {

    @Autowired
    private T_Category t_category;

    //  CREATE Category 
    @PostMapping("/createCategory")
    public ResponseEntity<?> createCategory(@RequestBody Category category) {
        try {
            Category created = t_category.CreateCategoty(category);
            return ResponseEntity.ok(created);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }

    //  GET All Categories  
    @GetMapping("/categories")
    public ResponseEntity<List<Category>> getAllCategories() {
        List<Category> categories = t_category.GetAllCategory();
        return ResponseEntity.ok(categories);
    }
}
