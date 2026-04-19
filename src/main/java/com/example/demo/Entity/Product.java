package com.example.demo.Entity;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="product")
public class Product 
{
	
	@Id
	@Column(name="product_id")
	@GeneratedValue(strategy=GenerationType.IDENTITY)
    int productId;
	
	@Column(name="product_name")
    String productName;
	
	@Column(name="description")
    String description;
	
	@Column(name="price")
    int price;
	
//	@Column(name="category_id")
//    int categoryId;
	
	@Column(name="section")
    String section;
	
//	@Column(name="brand_id")
//    int brandId;
	
	@Column(name="rating")
    BigDecimal rating;
	
	@Column(name="img_url")
    String imgUrl;
	
	
	
	
	@ManyToOne
	@JoinColumn(name = "category_id")
	private Category category;

	@ManyToOne
	@JoinColumn(name = "brand_id")
	private Brand brand;

	@OneToMany(mappedBy = "product")
	private List<Productvariant> variants;
	
	

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

//	public int getCategoryId() {
//		return categoryId;
//	}
//
//	public void setCategoryId(int categoryId) {
//		this.categoryId = categoryId;
//	}

	public String getSection() {
		return section;
	}

	public void setSection(String section) {
		this.section = section;
	}

//	public int getBrandId() {
//		return brandId;
//	}
//
//	public void setBrandId(int brandId) {
//		this.brandId = brandId;
//	}

	public BigDecimal getRating() {
		return rating;
	}

	public void setRating(BigDecimal rating) {
		this.rating = rating;
	}

	public String getImgUrl() {
		return imgUrl;
	}

	public void setImgUrl(String imgUrl) {
		this.imgUrl = imgUrl;
	}
	
	public Product() {
		// TODO Auto-generated constructor stub
	}
	
	
	// CATEGORY
	public Category getCategory() {
	    return category;
	}

	public void setCategory(Category category) {
	    this.category = category;
	}

	// BRAND
	public Brand getBrand() {
	    return brand;
	}

	public void setBrand(Brand brand) {
	    this.brand = brand;
	}
	
	

	// VARIANTS
	public List<Productvariant> getVariants() {
	    return variants;
	}

	public void setVariants(List<Productvariant> variants) {
	    this.variants = variants;
	}

	public Product(String productName,
            String description,
            int price,
            String section,
            BigDecimal rating,
            String imgUrl,
            Category category,
            Brand brand) {

 this.productName = productName;
 this.description = description;
 this.price = price;
 this.section = section;
 this.rating = rating;
 this.imgUrl = imgUrl;
 this.category = category;
 this.brand = brand;
 }

	
	
	@Override
	public boolean equals(Object o) {
	    if (this == o) return true;
	    if (!(o instanceof Product)) return false;

	    Product product = (Product) o;

	    return productId == product.productId;
	}

	@Override
	public int hashCode() {
	    return Objects.hash(productId);
	}
	
	
	
	

}
