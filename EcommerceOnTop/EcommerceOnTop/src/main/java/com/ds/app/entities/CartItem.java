package com.ds.app.entities;

import jakarta.annotation.Generated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

public class CartItem {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer cartItemId;
	private Integer quantity;
	
	
	@ManyToOne
	@JoinColumn(name="cart_id")
	private Cart cart;
	
	
	@ManyToOne
	@JoinColumn(name = "product_id")
	private Product product;
	
	
}
