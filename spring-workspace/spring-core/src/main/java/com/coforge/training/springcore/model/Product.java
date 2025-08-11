package com.coforge.training.springcore.model;

/**
* Author	:Virendra.1.Kumar
* Date		:Jul 30, 2025
* Time		:10:10:01 AM
* Project	:spring-core
*/

//Bean class for setter Injection using Annotation Configuration
public class Product {


	private String name;
	private double price;
	
	public void setName(String name) {
		this.name = name;
	}
	
	public void setPrice(double price) {
		this.price = price;
	}

	@Override
	public String toString() {
		return "Product [name=" + name + ", price=" + price + "]";
	}
	
	
}
