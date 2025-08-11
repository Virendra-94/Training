package com.coforge.training.productrestapi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

/**
* Author  :Virendra.1.Kumar
* Date    :Aug 4, 2025
* Time    :3:02:57 AM
* Project :product-restapi
*/

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class Address {
	@Id  //primary key
	@GeneratedValue(strategy = GenerationType.IDENTITY) //Auto Numbering from 1
    private Long addressId;
	
	private @NonNull String street;
	private @NonNull String city;
	private  int pincode;
	
	//foreign key relationship
	@OneToOne//one to one mapping
	@JoinColumn(name="dealer_id")//foreign key field
	private Dealer dealer;//Reference class object

	public Address(@NonNull String street, @NonNull String city, int pincode) {
		super();
		this.street = street;
		this.city = city;
		this.pincode = pincode;
	}
	
	
	
}
