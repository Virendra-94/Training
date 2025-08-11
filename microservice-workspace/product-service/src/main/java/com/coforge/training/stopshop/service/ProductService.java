package com.coforge.training.stopshop.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coforge.training.stopshop.model.Product;
import com.coforge.training.stopshop.repository.ProductRepository;

/**
* Author	:Virendra.1.Kumar
* Date 		:Aug 6, 2025
* Time		:3:34:32 PM
* Project	: product-service
*/

@Service
public class ProductService {

	@Autowired //DI Using Fields
	private ProductRepository prepo;
	
	public Product saveProduct(Product p)
	{
		return prepo.save(p);  //Invokes pre-defined method save() of JPA repository
	}
	
	public List<Product> listAll(){
		return prepo.findAll();  //Invokes pre-defined method findAll() of JPA repository
	}
	
	// Optional return type is to handle Null Pointer Exception
   public Optional<Product> getSingleProduct(long pid) {
	   return prepo.findById(pid);            //Invokes pre-defined method findById() of JPA repository
   }
}
