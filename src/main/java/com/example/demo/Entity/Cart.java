package com.example.demo.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Table(name="cart")
@Entity
public class Cart {

	
	
	@Id
	@Column(name="cart_id")
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int cartId;
	
	
	@Column(name="user_id")
	private int userId;
	
	
	@Column(name="variant_id", insertable = false, updatable = false)
	private int variantId;
	
	@Column(name="quantity")
	private int quantity;

	
	@ManyToOne
	@JoinColumn(name = "variant_id")
	private Productvariant productvariant;
	
	
	
	
	@Column(name="status")
	private String status;

	@Column(name="order_id")
	private int orderId;
	
	
	
	
	public String getStatus() {
	    return status;
	}

	public void setStatus(String status) {
	    this.status = status;
	}

	public int getOrderId() {
	    return orderId;
	}

	public void setOrderId(int orderId) {
	    this.orderId = orderId;
	}
	
	public Cart(int userId, int variantId, int quantity) {
		super();
		this.userId = userId;
		this.variantId = variantId;
		this.quantity = quantity;
	}
	
	


	public int getCartId() {
		return cartId;
	}



	public void setCartId(int cartId) {
		this.cartId = cartId;
	}



	public int getUserId() {
		return userId;
	}



	public void setUserId(int userId) {
		this.userId = userId;
	}



	public int getVariantId() {
		return variantId;
	}



	public void setVariantId(int variantId) {
		this.variantId = variantId;
	}



	public int getQuantity() {
		return quantity;
	}



	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
	public Productvariant getProductVariant() {
	    return productvariant;
	}
	public void setProductVariant(Productvariant productvariant) {
	    this.productvariant = productvariant;
	}
	
	public Cart() {
		// TODO Auto-generated constructor stub
	}
	
	
	
}
