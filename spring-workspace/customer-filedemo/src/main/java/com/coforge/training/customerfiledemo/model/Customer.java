package com.coforge.training.customerfiledemo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.Data;

/**
 * Author	:Virendra.1.Kumar
 * Date		:Aug 5, 2025
 * Time		:12:12:17 PM
 * Project	:customer-filedemo
 */

@Entity
@Data
public class Customer {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long customerId;

	private String firstName;

	private String lastName;

	@Lob
	private byte[] passport;

	@Lob
	private byte[] image;

}
