package com.ds.app.entities;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

public class WishlistItem {

	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer wishlistItemId;
	
	
	@ManyToOne
    @JoinColumn(name = "wishlist_id")
    private Wishlist wishlist;
	
	
	@ManyToOne
	@JoinColumn(name = "product_id")
	private Product product;
}
