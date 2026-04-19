package com.example.demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Category;
import com.example.demo.Repository.CategoryRepository;

@Service
public class CategoryService {

	@Autowired
	CategoryRepository catrepo;
	
	public List<Category> getDataByCategory(String type) {
	    return catrepo.findByCategoryType(type.toLowerCase());
	}
	
	
}
