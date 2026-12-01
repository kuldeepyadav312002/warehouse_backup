package com.warehouse.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.warehouse.models.Category;

import com.warehouse.repositories.CategoryRepository;
import com.warehouse.service.T_Category;

@Service
public class T_CategoryImpl implements T_Category {
	
	
	
	@Autowired
	private CategoryRepository categoryrepo;

	
	@Override
	public List<Category> GetAllCategory() {
	
		return categoryrepo.findAll();
	}

	@Override
	public Category getCategoryById(Integer categoryId) {
		// TODO Auto-generated method stub
		return categoryrepo.getById(categoryId);
	}

	@Override
	public Category CreateCategoty(Category category) {
		// TODO Auto-generated method stub
		return categoryrepo.save(category);
	}

	@Override
	public void deleteCategory(Integer id) {
		// TODO Auto-generated method stub
		
	}

	

}
