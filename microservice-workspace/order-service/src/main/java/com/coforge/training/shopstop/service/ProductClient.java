package com.coforge.training.shopstop.service;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.coforge.training.stopshop.model.Product;


/**
* Author	:Virendra.1.Kumar
* Date 		:Aug 6, 2025
* Time		:4:44:47 PM
* Project	: order-service
*/

//
//Create ProductClient using Feign to communicate with product-service
//* Automatically handles REST API calls to fetch product data
//* 
//* Feign is a declarative web service client. 
//* It simplifies HTTP API calls to other microservices.

@FeignClient(name="product-service")
public interface ProductClient {

	/*
	 * When integrating with external APIs using Spring Boot, a popular choice is the Feign client.
	 *  Feign is a declarative web service client that simplifies the process of making HTTP 
	 *  requests. With Spring Boot, you can easily create a Feign client by annotating an 
	 *  interface with the @ FeignClient annotation. This annotation specifies the API 
	 *  endpoint's base URL and other settings. Feign automatically generates the client 
	 *  code for making requests, making it a convenient and efficient way to 
	 *  consume web services.
	 */
	
	//Declare a method to be called from product-service using FeignClient
	@GetMapping("api/products/{pid}")
	public ResponseEntity<Product> getProductById(@PathVariable(value="pid") Long pId);
	
	//Get product details from another ms
	@GetMapping("api/products")
	public ResponseEntity<List<Product>> getAllProducts();
}
