package com.example.demo.Entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="productvariant")
public class Productvariant {

	private static final String GeneratedType = null;


	@Id
	@Column(name="variant_id")
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int variantId;
	
	
	
	@Column(name="color")
	private String color;
	
	@Column(name="size")
	private String size;
	
	@Column(name="discount")
	private BigDecimal discount;
	
	
	
	
	
	public BigDecimal getPrice() {
	    return price;
	}

	public void setPrice(BigDecimal price) {
	    this.price = price;
	}

	public int getVariantId() {
		return variantId;
	}

	
	@Column(name="price")
	private BigDecimal price;
	
	public void setVariantId(int variantId) {
		this.variantId = variantId;
	}

	

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public String getSize() {
		return size;
	}

	public void setSize(String size) {
		this.size = size;
	}

	public BigDecimal getDiscount() {
		return discount;
	}

	public void setDiscount(BigDecimal discount) {
		this.discount = discount;
	}

	public static String getGeneratedtype() {
		return GeneratedType;
	}
	
	
	
	
	public Productvariant() {
		// TODO Auto-generated constructor stub
	}

	public Productvariant( String color, String size, BigDecimal discount) {
		super();
		this.color = color;
		this.size = size;
		this.discount = discount;
	}
	
	@ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;
}
	
	

