package com.coforge.training.springcore.model;

/**
* Author	:Virendra.1.Kumar
* Date		:Jul 30, 2025
* Time		:11:19:46 AM
* Project	:spring-core
*/

/*
 * Example of using Spring Core Dependency Injection (DI) with an Employee1 class. 
 * This example will demonstrate how to inject dependencies into the Employee1 class, 
 * such as a Department and an Address1 using Java Configuration.
 */
 
public class Address1 {

	private String street;
	private String city;
	
	public Address1(String street, String city) {
		super();
		this.street = street;
		this.city = city;
	}
	
	@Override
	public String toString() {
		return "Address1 [street=" + street + ", city=" + city + "]";
	}
	
	
}
