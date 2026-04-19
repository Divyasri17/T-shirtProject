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
@Table(name="order_items")
public class OrderItems {

	@Id
	@Column(name="order_item_id")
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int orderItemId;
	
	@ManyToOne
	@JoinColumn(name = "order_id")
	private Orders order;
	
	@Column(name="variant_id")
	private int  variantId;
	
	@Column(name="quantity")
	private int  quantity;
	
	@Column(name="price")
	private BigDecimal price;
	
	

	
	
        public OrderItems() {
			// TODO Auto-generated constructor stub
		}

	public OrderItems(int orderId, int variantId, int quantity, BigDecimal price) {
		super();
		this.variantId = variantId;
		this.quantity = quantity;
		this.price = price;
	}

	public int getOrderItemId() {
		return orderItemId;
	}

	public void setOrderItemId(int orderItemId) {
		this.orderItemId = orderItemId;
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

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}
	
	public Orders getOrder() {
	    return order;
	}

	public void setOrder(Orders order) {
	    this.order = order;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
