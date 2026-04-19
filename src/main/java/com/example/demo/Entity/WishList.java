package com.example.demo.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Table(name="wishlist")
@Entity
public class WishList {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="wishlist_id")
	private int wishListId;
	
	@Column(name="user_id")
	private int userId;
	
	@Column(name="product_id")
	private int productId;
	
	public WishList() {
		// TODO Auto-generated constructor stub
	}

	public int getWishListId() {
		return wishListId;
	}



	public void setWishListId(int wishListId) {
		this.wishListId = wishListId;
	}



	public int getUserId() {
		return userId;
	}



	public void setUserId(int userId) {
		this.userId = userId;
	}



	public int getProductId() {
		return productId;
	}



	public void setProductId(int productId) {
		this.productId = productId;
	}



	public WishList(int userId, int productId) {
		super();
		this.userId = userId;
		this.productId = productId;
	}
	
	
}
