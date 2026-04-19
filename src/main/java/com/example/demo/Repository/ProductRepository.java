package com.example.demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Product;

public interface ProductRepository  extends JpaRepository<Product,Integer>{
	
	
	

	
	public List<Product> findByCategory_CategoryId(int categoryId);
	
	
	 public List<Product> findByCategory_CategoryName(String categoryName);
	 
}
