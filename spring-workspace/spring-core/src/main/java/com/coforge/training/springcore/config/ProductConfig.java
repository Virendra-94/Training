package com.coforge.training.springcore.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.coforge.training.springcore.model.Product;

/**
* Author	:Virendra.1.Kumar
* Date		:Jul 30, 2025
* Time		:10:15:10 AM
* Project	:spring-core
*/

@Configuration //Configuration of Bean Objects
@ComponentScan(basePackages = "com.coforge.training.springcore.model")
public class ProductConfig {

	@Bean
	public Product product1() {
		Product product = new Product();
		product.setName("Laptop");
		product.setPrice(58000.00);
		return product;
	}
	
	@Bean
	public Product product2() {
		Product product = new Product();
		product.setName("Smartphone");
		product.setPrice(18000.00);
		return product;
	}
	
	@Bean
	public Product product3() {
		Product product = new Product();
		product.setName("Tablet");
		product.setPrice(8000.00);
		return product;
	}
}
