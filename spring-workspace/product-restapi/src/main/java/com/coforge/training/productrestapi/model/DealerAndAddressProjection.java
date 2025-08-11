package com.coforge.training.productrestapi.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
* Author	:Virendra.1.Kumar
* Date		:Aug 5, 2025
* Time		:11:41:42 AM
* Project	:product-restapi
*/
//Model class to perform Inner Join Dealer & Address classes

@NoArgsConstructor
@AllArgsConstructor
@Data
public class DealerAndAddressProjection {

	
	   	private Long id;
		private String fname;
		private String lname;
		private String phoneNo;
		private String email;
		private String street;
		private  String city;
		private  int pincode;
}
