package com.ds.app.entities;

import java.time.LocalDate;
import java.util.List;

import jakarta.annotation.Generated;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class Customer {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer CustomerId;
	private String name;
	private String email;
	private String password;
	private Integer phoneNumber;
	private String address;
	private String role = "Customer";
	private LocalDate createdAt;
	
	
	@OneToOne(mappedBy = "customer" , cascade = CascadeType.ALL)
	private Cart cart;
	
	@OneToMany(mappedBy = "customer")
	 private List<Orders> orders;
	
	@OneToMany(mappedBy = "customer")
	private List<Review>reviews;
	
	
	@OneToOne(mappedBy = "customer")
	private Wishlist wishlist;
	
	
	

}
