package com.example.demo.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="brand")
public class Brand {

	
	@Id
	@Column(name="brand_id")
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int brandId;
	
	@Column(name="brand_name")
	private String brandName;

	
	public Brand() {
		// TODO Auto-generated constructor stub
	}
	
	public Brand(String brandName) {
		super();
		this.brandName = brandName;
	}



	public int getBrandId() {
		return brandId;
	}



	public void setBrandId(int brandId) {
		this.brandId = brandId;
	}



	public String getBrandName() {
		return brandName;
	}



	public void setBrandName(String brandName) {
		this.brandName = brandName;
	}
	
	
	
}
